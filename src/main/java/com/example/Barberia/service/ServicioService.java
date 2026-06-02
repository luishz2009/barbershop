package com.example.Barberia.service;


import com.example.Barberia.entity.Servicio;

import java.util.List;
import java.util.Optional;

public interface ServicioService {
    List<Servicio> findAll();
    Optional<Servicio> findById(Integer id);

    void deleteById(Integer id);

    Servicio save(Servicio servicio);
}
