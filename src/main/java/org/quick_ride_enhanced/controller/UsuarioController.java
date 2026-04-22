package org.quick_ride_enhanced.controller;

import org.quick_ride_enhanced.model.usuarioModel;
import org.quick_ride_enhanced.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public usuarioModel crear(@RequestBody usuarioModel usuario){
        return service.guardar(usuario);
    }

    @GetMapping
    public List<usuarioModel> listar(){
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id){
        service.eliminar(id);
    }

    @PutMapping
    public usuarioModel actualizar(@RequestBody usuarioModel usuario){
        return service.guardar(usuario);
    }

    @PostMapping("/login")
    public usuarioModel login(@RequestBody usuarioModel usuario){
        return service.login(usuario.getEmail(), usuario.getPassword());
    }

}
