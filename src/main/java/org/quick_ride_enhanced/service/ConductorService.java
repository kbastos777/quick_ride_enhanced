package org.quick_ride_enhanced.service;

import org.quick_ride_enhanced.model.conductorModel;
import org.quick_ride_enhanced.model.usuarioModel;
import org.quick_ride_enhanced.repository.ConductorRepository;
import org.quick_ride_enhanced.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConductorService {

    private final ConductorRepository repository;

    public ConductorService(ConductorRepository repository) {
        this.repository = repository;
    }

    public conductorModel guardar(conductorModel conductor){
        return repository.save(conductor);
    }

    public List<conductorModel> listar(){
        return repository.findAll();
    }

    public void eliminar(int id){
        repository.deleteById(id);
    }

    public conductorModel obtenerDisponible(){
        return repository.findFirstByDisponibleTrue().orElse(null);
    }

    public List<conductorModel> listarDisponibles(){
        return repository.findByDisponibleTrue();
    }
}
