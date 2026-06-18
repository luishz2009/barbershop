package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.DetalleVenta;
import com.example.Barberia.repository.DetalleVentaRepository;
import com.example.Barberia.service.DetalleVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

    @Autowired
    DetalleVentaRepository detalleVentaRepository;


    @Override
    public List<DetalleVenta> findAll() {
        return detalleVentaRepository.findAll();
    }

    @Override
    public Optional<DetalleVenta> findById(Integer id) {
        return detalleVentaRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        detalleVentaRepository.deleteById(id);
    }
    @Transactional
    @Override
    public void deleteByVentaId(Integer ventaId) {
        detalleVentaRepository.deleteByVentaVentaId(ventaId);
    }

    @Override
    public DetalleVenta save(DetalleVenta detalleVenta) {
        return detalleVentaRepository.save(detalleVenta);
    }
}
