package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.Cita;
import com.example.Barberia.repository.CitaRepository;
import com.example.Barberia.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService {
    @Autowired
    private final CitaRepository citaRepository;

    public CitaServiceImpl(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    @Override
    public List<Cita> findAll() {
        return citaRepository.findAll();
    }

    @Override
    public Optional<Cita> findById(Integer id) {
        return citaRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        citaRepository.deleteById(id);
    }

    @Override
    public Cita save(Cita cita) {

        List<Cita> citasEmpleado =
                citaRepository.findByEmpleadoEmpleadoId(
                        cita.getEmpleado().getEmpleadoId());

        for (Cita existente : citasEmpleado) {

            // Si es la misma fecha
            if (existente.getFechaCita().equals(cita.getFechaCita())) {

                boolean cruzaHorario =

                        cita.getHoraInicio()
                                .isBefore(existente.getHoraFin())

                                &&

                                cita.getHoraFin()
                                        .isAfter(existente.getHoraInicio());

                if (cruzaHorario) {

                    throw new IllegalArgumentException(
                            "El empleado ya tiene una cita programada en ese horario"
                    );

                }

            }

        }

        return citaRepository.save(cita);

    }

}
