package com.example.Barberia.service;

import com.example.Barberia.entity.Empleado;

import java.util.List;
import java.util.Optional;

public interface EmpleadoService {

    List<Empleado> findAll();
    Optional<Empleado> findById(Integer id);

    void deleteById(Integer id);

    Empleado save(Empleado empleado);
}
