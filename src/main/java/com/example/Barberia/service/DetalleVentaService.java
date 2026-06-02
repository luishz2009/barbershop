package com.example.Barberia.service;

import com.example.Barberia.entity.DetalleVenta;

import java.util.List;
import java.util.Optional;

public interface DetalleVentaService {

    List<DetalleVenta> findAll();

    Optional<DetalleVenta> findById(Integer id);

    void deleteById(Integer id);

    DetalleVenta save(DetalleVenta detalleVenta);
}
