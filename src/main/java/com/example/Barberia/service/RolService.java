package com.example.Barberia.service;

import com.example.Barberia.entity.Rol;

import java.util.List;
import java.util.Optional;

public interface RolService {

    List<Rol> findAll();
    Optional<Rol> findById(Integer id);
    void deleteById(Integer id);
    Rol save(Rol rol);
}
