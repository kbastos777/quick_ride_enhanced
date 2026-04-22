package org.quick_ride_enhanced.service;

import org.quick_ride_enhanced.model.EstadoViaje;
import org.quick_ride_enhanced.model.conductorModel;
import org.quick_ride_enhanced.model.usuarioModel;
import org.quick_ride_enhanced.model.viajeModel;
import org.quick_ride_enhanced.repository.ConductorRepository;
import org.quick_ride_enhanced.repository.ViajeRepository;
import org.springframework.stereotype.Service;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import java.util.List;

@Service
public class ViajeService {

    private final ViajeRepository viajeRepository;
    private final ConductorRepository conductorRepository;
    private final UsuarioService usuarioService;
    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);


    private static final float TARIFA_BASE = 500;
    private static final float COSTO_POR_KM = 250;

    public ViajeService(ViajeRepository viajeRepository,
                        ConductorRepository conductorRepository,
                        UsuarioService usuarioService) {
        this.viajeRepository = viajeRepository;
        this.conductorRepository = conductorRepository;
        this.usuarioService = usuarioService;
    }

    // Crear viaje (solicitud)
    public viajeModel solicitarViaje(viajeModel viaje){

        usuarioModel usuario =
                usuarioService.obtenerPorId(
                        viaje.getUsuario().getIdUsuario()
                );

        viaje.setUsuario(usuario);

        float tarifa = calcularTarifa(viaje.getDistanciaKm());
        viaje.setTarifa(tarifa);

        viaje.setEstado(EstadoViaje.PENDIENTE);

        viaje = viajeRepository.save(viaje);

        // intentar asignar automáticamente
        conductorModel conductor =
                conductorRepository.findFirstByDisponibleTrue().orElse(null);

        if(conductor != null){

            viaje.setConductor(conductor);
            viaje.setEstado(EstadoViaje.EN_CAMINO);

            conductor.setDisponible(false);
            conductorRepository.save(conductor);

            viaje = viajeRepository.save(viaje);

            final int viajeId = viaje.getId().intValue();

            // iniciar en 5s
            scheduler.schedule(() -> iniciarViaje(viajeId),
                    5, TimeUnit.SECONDS);

            // finalizar en 20s
            scheduler.schedule(() -> finalizarViaje(viajeId),
                    20, TimeUnit.SECONDS);
        }

        return viaje;
    }



    // asignar conductor
    public viajeModel asignarConductor(Long id){

        viajeModel viaje = viajeRepository.findById((long) Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Viaje no encontrado"));

        conductorModel conductor = conductorRepository
                .findFirstByDisponibleTrue()
                .orElse(null);

        if(conductor == null){
            throw new RuntimeException("No hay conductores disponibles");
        }

        viaje.setConductor(conductor);
        viaje.setEstado(EstadoViaje.EN_CAMINO);

        conductor.setDisponible(false);
        conductorRepository.save(conductor);

        viaje = viajeRepository.save(viaje);

        final int viajeId = viaje.getId().intValue();

        // iniciar automáticamente después de 5 segundos
        scheduler.schedule(() -> iniciarViaje(viajeId),
                5, TimeUnit.SECONDS);

        // finalizar automáticamente después de 15 segundos
        scheduler.schedule(() -> finalizarViaje(viajeId),
                15, TimeUnit.SECONDS);

        return viaje;
    }


    public viajeModel obtenerUltimo(Long usuarioId){
        return viajeRepository
                .findTopByUsuario_IdUsuarioOrderByIdDesc(usuarioId)
                .orElse(null);
    }



    // iniciar viaje
    public viajeModel iniciarViaje(int idViaje){
        viajeModel viaje = viajeRepository.findById((long) idViaje).orElseThrow();

        viaje.setEstado(EstadoViaje.EN_PROGRESO);

        return viajeRepository.save(viaje);
    }

    // finalizar viaje
    public viajeModel finalizarViaje(int idViaje){

        viajeModel viaje = viajeRepository.findById((long) idViaje)
                .orElseThrow(() -> new RuntimeException("Viaje no encontrado"));

        viaje.setEstado(EstadoViaje.FINALIZADO);

        if(viaje.getConductor() != null){
            conductorModel c = viaje.getConductor();
            c.setDisponible(true);
            conductorRepository.save(c);
        }

        return viajeRepository.save(viaje);
    }

    // listar historial
    public List<viajeModel> listar(){
        return viajeRepository.findAll();
    }

    //Calificar viaje
    public viajeModel calificarViaje(int idViaje, int estrellas){

        if(estrellas < 1 || estrellas > 5){
            throw new RuntimeException("Calificación debe ser entre 1 y 5");
        }

        viajeModel viaje = viajeRepository.findById((long) idViaje).orElseThrow();

        viaje.setCalificacion(estrellas);

        return viajeRepository.save(viaje);
    }

    public List<viajeModel> historialUsuario(int idUsuario){
        return viajeRepository.findByUsuario_IdUsuario(idUsuario);
    }

    public List<viajeModel> historialConductor(int idConductor){
        return viajeRepository.findByConductor_IdConductor(idConductor);
    }

    public List<viajeModel> obtenerPorUsuario(Long usuarioId){
        return viajeRepository.findByUsuario_IdUsuario(usuarioId.intValue());
    }

    public float calcularTarifa(float distanciaKm){
        return TARIFA_BASE + (distanciaKm * COSTO_POR_KM);
    }

    public viajeModel cancelarViaje(int idViaje){

        viajeModel viaje = viajeRepository.findById((long) idViaje)
                .orElseThrow(() -> new RuntimeException("Viaje no encontrado"));

        if(viaje.getEstado() == EstadoViaje.FINALIZADO){
            throw new RuntimeException("No se puede cancelar un viaje finalizado");
        }

        viaje.setEstado(EstadoViaje.CANCELADO);

        if(viaje.getConductor() != null){
            conductorModel c = viaje.getConductor();
            c.setDisponible(true);
            conductorRepository.save(c);
        }

        return viajeRepository.save(viaje);
    }


    public usuarioModel obtenerUsuarioPorId(int id){
        return usuarioService.obtenerPorId(id);
    }

}
