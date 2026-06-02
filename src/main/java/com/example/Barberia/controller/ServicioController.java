package com.example.Barberia.controller;


import com.example.Barberia.entity.Servicio;
import com.example.Barberia.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/servicios")
public class ServicioController {

    @Autowired
    ServicioService servicioService;

    @GetMapping
    public ArrayList<Servicio> getServicios(){
        return (ArrayList<Servicio>) servicioService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Servicio> servicioById(@PathVariable("id") Integer id){
        return servicioService.findById(id);
    }
    @PostMapping
    public Servicio createServicio(@RequestBody Servicio servicio){
        return servicioService.save(servicio);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        servicioService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Servicio updateById(@PathVariable ("id") Integer id, @RequestBody Servicio servicio){
        Servicio updateServicio = servicioService.findById(id).orElseThrow(null);
        updateServicio.setNombreServicio(servicio.getNombreServicio());
        updateServicio.setDescripcion((servicio.getDescripcion()));
        updateServicio.setPrecio(servicio.getPrecio());
        updateServicio.setDuracionMinutos(servicio.getDuracionMinutos());
        updateServicio.setEstado(servicio.getEstado());

        servicioService.save(updateServicio);
        return updateServicio;
    }
}
