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
        return citaRepository.save(cita);
    }

    @Override
    public Cita updateCita(Integer id, Cita cita) {

        Cita updateCita = citaRepository.findById(id).orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        updateCita.setCliente(cita.getCliente());
        updateCita.setEmpleado(cita.getEmpleado());
        updateCita.setFechaCita(cita.getFechaCita());
        updateCita.setHoraInicio(cita.getHoraInicio());
        updateCita.setHoraFin(cita.getHoraFin());
        updateCita.setEstadoCita(cita.getEstadoCita());
        updateCita.setObservacion(cita.getObservacion());
        updateCita.setFechaRegistro(cita.getFechaRegistro());
        return citaRepository.save(updateCita);
    }
}
