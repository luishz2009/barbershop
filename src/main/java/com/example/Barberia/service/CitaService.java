package com.example.Barberia.service;

import com.example.Barberia.entity.Cita;

import java.util.List;
import java.util.Optional;

public interface CitaService {

    List<Cita> findAll();

    Optional<Cita> findById(Integer id);

    void deleteById(Integer id);

    Cita save(Cita cita);

    Cita updateCita(Integer id, Cita cita);


}
