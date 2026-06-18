package com.example.Barberia.controller;

import com.example.Barberia.entity.Cita;
import com.example.Barberia.entity.DetalleCita;
import com.example.Barberia.service.DetalleCitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/detalleCita")
public class DetalleCitaController {

    @Autowired
    DetalleCitaService detalleCitaService;

    @GetMapping
    public ArrayList<DetalleCita> getDetalleCita(){
        return (ArrayList<DetalleCita>) detalleCitaService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<DetalleCita> detalleCitaById(@PathVariable("id") Integer id){
        return detalleCitaService.findById(id);
    }
    @PostMapping
    public DetalleCita createDetalleCita(@RequestBody DetalleCita detalleCita){
        return detalleCitaService.save(detalleCita);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        detalleCitaService.deleteById(id);
    }

    @DeleteMapping("/cita/{citaId}")
    public void deleteByCita(@PathVariable ("citaId") Integer citaId){
        detalleCitaService.deleteByCitaCitaId(citaId);
    }

    @PutMapping("/{id}")
    public DetalleCita updateById(@PathVariable ("id") Integer id, @RequestBody DetalleCita detalleCita) {
        DetalleCita updateDetalleCita = detalleCitaService.findById(id).orElseThrow(null);
        updateDetalleCita.setCita(detalleCita.getCita());
        updateDetalleCita.setServicio(detalleCita.getServicio());
        updateDetalleCita.setPrecio(detalleCita.getPrecio());

        detalleCitaService.save(updateDetalleCita);
        return  updateDetalleCita;

    }
}
