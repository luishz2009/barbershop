package com.example.Barberia.repository;

import com.example.Barberia.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {

    List<Cita> findByEmpleadoEmpleadoId(Integer empleadoId);

}
