package com.example.Barberia.repository;

import com.example.Barberia.entity.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Integer> {
    @Transactional
    void deleteByVentaVentaId(Integer ventaId);

}
