package com.example.Barberia.controller;

import com.example.Barberia.entity.Cliente;
import com.example.Barberia.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    ClienteService clienteService;

    @GetMapping
    public ArrayList<Cliente> getClientes(){
        return (ArrayList<Cliente>) clienteService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Cliente> clienteById(@PathVariable ("id") Integer id){
        return clienteService.findById(id);
    }
    @PostMapping
    public Cliente createCliente(@RequestBody Cliente cliente){
        return clienteService.save(cliente);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ("id") Integer id){
        clienteService.deleteById(id);
    }
    @PutMapping("/{id}")
    public Cliente updateById(@PathVariable ("id") Integer id, @RequestBody Cliente cliente){
        Cliente updateCliente = clienteService.findById(id).orElseThrow(null);
        updateCliente.setNombres(cliente.getNombres());
        updateCliente.setApellidos(cliente.getApellidos());
        updateCliente.setTelefono(cliente.getTelefono());
        updateCliente.setCorreo(cliente.getCorreo());
        updateCliente.setFechaRegistro(cliente.getFechaRegistro());
        updateCliente.setEstado(cliente.getEstado());

        clienteService.save(updateCliente);
        return updateCliente;
    }
}
