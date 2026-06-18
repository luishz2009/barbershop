package com.example.Barberia.controller;

import com.example.Barberia.entity.Rol;
import com.example.Barberia.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/roles")
public class RolController {

    @Autowired
    RolService rolService;

    @GetMapping
    public ArrayList<Rol> getRoles(){
        return (ArrayList<Rol>) rolService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Rol> rolById(@PathVariable("id") Integer id) {
        return rolService.findById(id);
    }

    @PostMapping
    public Rol createRol(@RequestBody Rol rol){
        return rolService.save(rol);
    }

    @PutMapping("/{id}")
    public Rol updateById(@PathVariable("id") Integer id, @RequestBody Rol rol){
        Rol updateRol = rolService.findById(id).orElseThrow(null);
        updateRol.setNombreRol(rol.getNombreRol());
        updateRol.setEstado(rol.getEstado());

        rolService.save(updateRol);
        return updateRol;
    }
}
