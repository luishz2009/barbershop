package com.example.Barberia.service;

import com.example.Barberia.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> findAll();
    Optional<Usuario> findById(Integer id);
    void deleteById(Integer id);
    Usuario save(Usuario usuario);
}
