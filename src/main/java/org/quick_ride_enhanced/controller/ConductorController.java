package org.quick_ride_enhanced.controller;

import org.quick_ride_enhanced.model.conductorModel;
import org.quick_ride_enhanced.service.ConductorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conductores")
public class ConductorController {

    private final ConductorService service;

    public ConductorController(ConductorService service) {
        this.service = service;
    }

    @PostMapping
    public conductorModel crear(@RequestBody conductorModel conductor){
        return service.guardar(conductor);
    }

    @GetMapping
    public List<conductorModel> listar(){
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id){
        service.eliminar(id);
    }

    @PutMapping
    public conductorModel actualizar(@RequestBody conductorModel conductor){
        return service.guardar(conductor);
    }
}
