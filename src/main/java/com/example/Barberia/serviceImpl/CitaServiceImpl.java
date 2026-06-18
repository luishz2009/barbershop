package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.Cita;
import com.example.Barberia.entity.Cliente;
import com.example.Barberia.entity.Empleado;
import com.example.Barberia.repository.CitaRepository;
import com.example.Barberia.repository.ClienteRepository;
import com.example.Barberia.repository.DetalleCitaRepository;
import com.example.Barberia.repository.EmpleadoRepository;
import com.example.Barberia.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService {
    @Autowired
    private final CitaRepository citaRepository;

    @Autowired
    private final DetalleCitaRepository detalleCitaRepository;

    @Autowired
    private final EmpleadoRepository empleadoRepository;

    @Autowired
    private final ClienteRepository clienteRepository;

    public CitaServiceImpl(CitaRepository citaRepository, DetalleCitaRepository detalleCitaRepository, EmpleadoRepository empleadoRepository, ClienteRepository clienteRepository) {
        this.citaRepository = citaRepository;
        this.detalleCitaRepository = detalleCitaRepository;
        this.empleadoRepository = empleadoRepository;
        this.clienteRepository = clienteRepository;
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

        detalleCitaRepository.deleteByCitaCitaId(id);
        citaRepository.deleteById(id);
    }

    @Override
    public Cita save(Cita cita) {

        //Validar que no se ingrese una fecha anterior a la actual
        if(cita.getFechaCita().isBefore(LocalDate.now())){

            throw new IllegalArgumentException(
                    "No es posible registrar citas en fechas anteriores a la actual"
            );

        }
        // Validar Hora anterior (si la cita es hoy)
        if(cita.getFechaCita().equals(LocalDate.now())){

            LocalTime horaActual = LocalTime.now();

            if(cita.getHoraInicio().isBefore(horaActual)){

                throw new IllegalArgumentException(
                        "No es posible registrar una cita en una hora que ya pasó"
                );

            }

        }
        //Validar Hora final
        if(!cita.getHoraFin().isAfter(cita.getHoraInicio())){

            throw new IllegalArgumentException(
                    "La hora fin debe ser mayor que la hora inicio"
            );

        }

        Empleado empleado = empleadoRepository.findById(cita.getEmpleado().getEmpleadoId())
                .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado"));

        if (!empleado.getEstado()) {
            throw new IllegalArgumentException("No es posible programar una cita con un empleado inactivo");
        }

        Cliente cliente = clienteRepository.findById(cita.getCliente().getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        if (!cliente.getEstado()) {
            throw new IllegalArgumentException("No es posible programar una cita con un cliente inactivo");
        }

        List<Cita> citasEmpleado =
                citaRepository.findByEmpleadoEmpleadoId(
                        cita.getEmpleado().getEmpleadoId());


        for (Cita existente : citasEmpleado) {

            // Ignorar la misma cita cuando se edita
            if (cita.getCitaId() != null
                    && existente.getCitaId().equals(cita.getCitaId())) {

                continue;

            }

            // Si es la fecha actual
            //Validar que no se cruce el horario de dos citas de un barbero a la misma hora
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
