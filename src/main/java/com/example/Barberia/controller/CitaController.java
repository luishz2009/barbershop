package com.example.Barberia.controller;

import com.example.Barberia.entity.Cita;
import com.example.Barberia.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/citas")
public class CitaController {
    @Autowired
    CitaService citaService;

    @GetMapping
    public ArrayList<Cita> getCitas(){
        return (ArrayList<Cita>) citaService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Cita> citaById(@PathVariable("id") Integer id){
        return citaService.findById(id);
    }
    @PostMapping
    public Cita createCita(@RequestBody Cita cita){
        return citaService.save(cita);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        citaService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Cita updateById(@PathVariable ("id") Integer id, @RequestBody Cita cita){
        Cita updateCita = citaService.findById(id).orElseThrow(null);
        updateCita.setCliente(cita.getCliente());
        updateCita.setEmpleado(cita.getEmpleado());
        updateCita.setFechaCita(cita.getFechaCita());
        updateCita.setHoraInicio(cita.getHoraInicio());
        updateCita.setHoraFin(cita.getHoraFin());
        updateCita.setEstadoCita(cita.getEstadoCita());
        updateCita.setObservacion(cita.getObservacion());
        updateCita.setFechaRegistro(cita.getFechaRegistro());

        citaService.save(updateCita);
        return updateCita;
    }
}
