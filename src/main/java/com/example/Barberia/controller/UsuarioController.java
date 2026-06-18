package com.example.Barberia.controller;

import com.example.Barberia.entity.Usuario;
import com.example.Barberia.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping
    public ArrayList<Usuario> getUsuarios(){
        return (ArrayList<Usuario>) usuarioService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Usuario> rolById(@PathVariable("id") Integer id) {
        return usuarioService.findById(id);
    }

    @PostMapping
    public Usuario createUsuario(@RequestBody Usuario usuario){
        return usuarioService.save(usuario);
    }

    @PutMapping("/{id}")
    public Usuario updateById(@PathVariable("id") Integer id, @RequestBody Usuario usuario){

        Usuario updateUsuario = usuarioService.findById(id).orElseThrow(null);
        updateUsuario.setRol(usuario.getRol());
        updateUsuario.setNombreUsuario(usuario.getNombreUsuario());
        updateUsuario.setCorreo(usuario.getCorreo());
        updateUsuario.setClave(usuario.getClave());
        updateUsuario.setEstado(usuario.getEstado());
        updateUsuario.setFechaCreacion(usuario.getFechaCreacion());

        usuarioService.save(updateUsuario);
        return updateUsuario;
    }

}
