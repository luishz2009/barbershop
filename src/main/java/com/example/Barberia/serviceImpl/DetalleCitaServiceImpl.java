package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.DetalleCita;
import com.example.Barberia.repository.DetalleCitaRepository;
import com.example.Barberia.service.DetalleCitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleCitaServiceImpl implements DetalleCitaService {
    @Autowired
    DetalleCitaRepository detalleCitaRepository;

    @Override
    public List<DetalleCita> findAll() {
        return detalleCitaRepository.findAll();
    }

    @Override
    public Optional<DetalleCita> findById(Integer id) {
        return detalleCitaRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        detalleCitaRepository.deleteById(id);
    }

    @Transactional
    @Override
    public void deleteByCitaCitaId(Integer citaId) {
        detalleCitaRepository.deleteByCitaCitaId(citaId);
    }

    @Override
    public DetalleCita save(DetalleCita detalleCita) {
        return detalleCitaRepository.save(detalleCita);
    }
}
