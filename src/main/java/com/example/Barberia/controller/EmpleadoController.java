package com.example.Barberia.controller;

import com.example.Barberia.entity.Empleado;
import com.example.Barberia.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    @Autowired
    EmpleadoService empleadoService;

    @GetMapping
    public ArrayList<Empleado> getEmpleados(){
        return (ArrayList<Empleado>) empleadoService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Empleado> empleadoById(@PathVariable("id") Integer id){
        return empleadoService.findById(id);
    }
    @PostMapping
    public Empleado createEmpleado(@RequestBody Empleado empleado){
        return empleadoService.save(empleado);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        empleadoService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Empleado updateById(@PathVariable ("id") Integer id, @RequestBody Empleado empleado){
        Empleado updateEmpleado = empleadoService.findById(id).orElse(null);
        updateEmpleado.setNombres(empleado.getNombres());
        updateEmpleado.setApellidos(empleado.getApellidos());
        updateEmpleado.setTelefono(empleado.getTelefono());
        updateEmpleado.setCorreo(empleado.getCorreo());
        updateEmpleado.setCargo(empleado.getCargo());
        updateEmpleado.setPorcentajeComision(empleado.getPorcentajeComision());
        updateEmpleado.setEstado(empleado.getEstado());

        empleadoService.save(updateEmpleado);
        return updateEmpleado;
    }
}
