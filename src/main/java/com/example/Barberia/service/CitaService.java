package com.example.Barberia.service;

import com.example.Barberia.entity.Cita;
import com.example.Barberia.repository.CitaRepository;

import java.util.List;
import java.util.Optional;

public interface CitaService {

    List<Cita> findAll();

    Optional<Cita> findById(Integer id);

    void deleteById(Integer id);

    default Cita save(Cita cita) {

        CitaRepository citaRepository = null;
        List<Cita> citasEmpleado =
                citaRepository.findByEmpleadoEmpleadoId(
                        cita.getEmpleado().getEmpleadoId());

        for (Cita existente : citasEmpleado) {

            if(existente.getFechaCita().equals(cita.getFechaCita())) {

                boolean cruzaHorario =

                        cita.getHoraInicio()
                                .isBefore(existente.getHoraFin())

                                &&

                                cita.getHoraFin()
                                        .isAfter(existente.getHoraInicio());

                if(cruzaHorario){

                    throw new IllegalArgumentException(
                            "El empleado ya tiene una cita programada en ese horario");

                }

            }

        }

        return citaRepository.save(cita);

    }
}
