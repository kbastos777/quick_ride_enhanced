package org.quick_ride_enhanced.controller;

import org.quick_ride_enhanced.model.viajeModel;
import org.quick_ride_enhanced.service.ViajeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/viajes")
public class ViajeController {

    private final ViajeService service;

    public ViajeController(ViajeService service) {
        this.service = service;
    }

    @PostMapping
    public viajeModel solicitar(@RequestBody viajeModel viaje){
        return service.solicitarViaje(viaje);
    }

    @PutMapping("/{id}/asignar")
    public viajeModel asignar(@PathVariable int id){
        return service.asignarConductor((long) id);
    }

    @PutMapping("/{id}/iniciar")
    public viajeModel iniciar(@PathVariable int id){
        return service.iniciarViaje(id);
    }

    @PutMapping("/{id}/finalizar")
    public viajeModel finalizar(@PathVariable int id){
        return service.finalizarViaje(id);
    }

    @GetMapping
    public List<viajeModel> listar(){
        return service.listar();
    }

    @PutMapping("/{id}/calificar/{estrellas}")
    public viajeModel calificar(@PathVariable int id,
                                @PathVariable int estrellas){
        return service.calificarViaje(id, estrellas);
    }

    @PostMapping("/{id}/calificar/{calificacion}")
    public viajeModel calificar(
            @PathVariable Long id,
            @PathVariable int calificacion){

        return service.calificarViaje(Math.toIntExact(id), calificacion);
    }

    @GetMapping("/usuario/{id}")
    public List<viajeModel> historialUsuario(@PathVariable int id){
        return service.historialUsuario(id);
    }

    @GetMapping("/conductor/{id}")
    public List<viajeModel> historialConductor(@PathVariable int id){
        return service.historialConductor(id);
    }

    @GetMapping("/calcular")
    public double calcular(@RequestParam float distancia){
        return service.calcularTarifa(distancia);
    }

    @GetMapping("/ultimo/{usuarioId}")
    public viajeModel obtenerUltimo(@PathVariable Long usuarioId){
        return service.obtenerUltimo(usuarioId);
    }

    @PutMapping("/{id}/cancelar")
    public viajeModel cancelar(@PathVariable int id){
        return service.cancelarViaje(id);
    }



}