package com.example.Barberia.repository;

import com.example.Barberia.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VentaRepository extends JpaRepository<Venta, Integer> {

    Optional<Venta> findByCitaCitaId(Integer citaId);
}
