package org.quick_ride_enhanced.service;

import org.quick_ride_enhanced.model.usuarioModel;
import org.quick_ride_enhanced.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public usuarioModel guardar(usuarioModel usuario){
        return repository.save(usuario);
    }

    public List<usuarioModel> listar(){
        return repository.findAll();
    }

    public void eliminar(int id){
        repository.deleteById(id);
    }

    public usuarioModel login(String email, String password){

        usuarioModel usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if(!usuario.getPassword().equals(password)){
            throw new RuntimeException("Password incorrecto");
        }

        return usuario;
    }

    public usuarioModel obtenerPorId(int id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

}
