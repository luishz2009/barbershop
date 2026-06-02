package com.example.Barberia.controller;

import com.example.Barberia.entity.DetalleVenta;
import com.example.Barberia.service.DetalleVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/detalleVenta")
public class DetalleVentaController {

    @Autowired
    DetalleVentaService detalleVentaService;

    @GetMapping
    public ArrayList<DetalleVenta> getDetalleVenta(){
        return (ArrayList<DetalleVenta>) detalleVentaService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<DetalleVenta> DetalleVentaById(@PathVariable("id") Integer id){
        return detalleVentaService.findById(id);
    }
    @PostMapping
    public DetalleVenta createDetalleVenta(@RequestBody DetalleVenta detalleVenta){
        return detalleVentaService.save(detalleVenta);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        detalleVentaService.deleteById(id);
    }

    @PutMapping("/{id}")
    public DetalleVenta updateDetalleVentaById(@PathVariable ("id") Integer id, @RequestBody DetalleVenta detalleVenta){
        DetalleVenta updateDetalleVenta = detalleVentaService.findById(id).orElseThrow(null);
        updateDetalleVenta.setVenta(detalleVenta.getVenta());
        updateDetalleVenta.setTipoItem(detalleVenta.getTipoItem());
        updateDetalleVenta.setDescripcion(detalleVenta.getDescripcion());
        updateDetalleVenta.setCantidad(detalleVenta.getCantidad());
        updateDetalleVenta.setPrecioUnitario(detalleVenta.getPrecioUnitario());
        updateDetalleVenta.setSubtotal(detalleVenta.getSubtotal());
        updateDetalleVenta.setFechaPago(detalleVenta.getFechaPago());
        updateDetalleVenta.setMetodoPago(detalleVenta.getMetodoPago());
        updateDetalleVenta.setValorPagado(detalleVenta.getValorPagado());

        detalleVentaService.save(updateDetalleVenta);
        return updateDetalleVenta;
    }
}
