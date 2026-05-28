package com.example.Barberia.service;

import com.example.Barberia.entity.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {

    List<Cliente> findAll();
    Optional<Cliente> findById(Integer id);

    void deleteById(Integer id);

    Cliente save(Cliente cliente);

    Cliente updateCita(Integer id, Cliente cliente);
}
