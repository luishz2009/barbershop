package com.example.Barberia.controller;

import com.example.Barberia.entity.Venta;
import com.example.Barberia.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    VentaService ventaService;

    @GetMapping
    public ArrayList<Venta> getVentas(){
        return (ArrayList<Venta>) ventaService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Venta> citaById(@PathVariable("id") Integer id){
        return ventaService.findById(id);
    }
    @PostMapping
    public ResponseEntity<?> createVenta(@RequestBody Venta venta){

        try{

            return ResponseEntity.ok(ventaService.save(venta));

        }catch (IllegalArgumentException e){

            return ResponseEntity.badRequest().body(e.getMessage());

        }

    }


    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        ventaService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Venta updateById(@PathVariable ("id") Integer id, @RequestBody Venta venta){
        Venta updateVenta = ventaService.findById(id).orElseThrow(null);
        updateVenta.setCita(venta.getCita());
        updateVenta.setCliente(venta.getCliente());
        updateVenta.setEmpleado(venta.getEmpleado());
        updateVenta.setFechaVenta(venta.getFechaVenta());
        updateVenta.setTotal(venta.getTotal());
        updateVenta.setEstado(venta.getEstado());

        ventaService.save(updateVenta);
        return updateVenta;
    }
}
