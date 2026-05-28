package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.Cliente;
import com.example.Barberia.repository.ClienteRepository;
import com.example.Barberia.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {
    @Autowired
    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> findById(Integer id) {
        return clienteRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente updateCita(Integer id, Cliente cliente) {
        Cliente updateCliente = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        updateCliente.setNombres(cliente.getNombres());
        updateCliente.setApellidos(cliente.getApellidos());
        updateCliente.setTelefono(cliente.getTelefono());
        updateCliente.setCorreo(cliente.getCorreo());
        updateCliente.setFechaRegistro(cliente.getFechaRegistro());
        updateCliente.setEstado(cliente.getEstado());

        return clienteRepository.save(updateCliente);
    }
}
