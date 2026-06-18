package com.example.Barberia.repository;

import com.example.Barberia.entity.DetalleCita;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleCitaRepository extends JpaRepository<DetalleCita, Integer> {

    //Para que cuando se elimine una cita, se puedan eliminar los detalles de la cita
    @Transactional
    void deleteByCitaCitaId(Integer citaId);
}
