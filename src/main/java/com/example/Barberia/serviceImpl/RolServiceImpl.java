package com.example.Barberia.serviceImpl;

import com.example.Barberia.entity.Rol;
import com.example.Barberia.repository.RolRepository;
import com.example.Barberia.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<Rol> findAll() {
        return rolRepository.findAll();
    }

    @Override
    public Optional<Rol> findById(Integer id) {
        return rolRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        rolRepository.deleteById(id);
    }

    @Override
    public Rol save(Rol rol) {
        return rolRepository.save(rol);
    }
}
