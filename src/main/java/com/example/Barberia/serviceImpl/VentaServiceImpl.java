package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.Venta;
import com.example.Barberia.repository.VentaRepository;
import com.example.Barberia.service.DetalleVentaService;
import com.example.Barberia.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
public class VentaServiceImpl implements VentaService {

    @Autowired
    private final VentaRepository ventaRepository;

    @Autowired
    private DetalleVentaService detalleVentaService;

    public VentaServiceImpl(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    @Override
    public List<Venta> findAll() {
        return ventaRepository.findAll();
    }

    @Override
    public Optional<Venta> findById(Integer id) {
        return ventaRepository.findById(id);
    }

    @Transactional
    @Override
    public void deleteById(Integer id) {

        detalleVentaService.deleteByVentaId(id);

        ventaRepository.deleteById(id);
    }

    @Override
    public Venta save(Venta venta) {

        Optional<Venta> ventaExistente =
                ventaRepository.findByCitaCitaId(
                        venta.getCita().getCitaId());

        if(ventaExistente.isPresent()){

            // Permitir actualizar la misma venta
            if(venta.getVentaId() == null ||
                    !ventaExistente.get().getVentaId()
                            .equals(venta.getVentaId())){

                throw new IllegalArgumentException(
                        "La cita ya fue facturada"
                );

            }

        }

        return ventaRepository.save(venta);
    }
}
