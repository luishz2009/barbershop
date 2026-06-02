package com.example.Barberia.service;

import com.example.Barberia.entity.Venta;

import java.util.List;
import java.util.Optional;

public interface VentaService {

    List<Venta> findAll();

    Optional<Venta> findById(Integer id);

    void deleteById(Integer id);

    Venta save(Venta venta);
}
