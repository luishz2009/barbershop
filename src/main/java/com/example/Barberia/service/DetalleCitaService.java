package com.example.Barberia.service;

import com.example.Barberia.entity.DetalleCita;

import java.util.List;
import java.util.Optional;

public interface DetalleCitaService {
    List<DetalleCita> findAll();

    Optional<DetalleCita> findById(Integer id);

    void deleteById(Integer id);

    DetalleCita save(DetalleCita detalleCita);
}
