package com.exe.flowfit.service;

import com.exe.flowfit.Entity.Administrador;
import com.exe.flowfit.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdministradorService {

    @Autowired
    private AdministradorRepository administradorRepository;

    public List<Administrador> findAll() {
        return administradorRepository.findAll();
    }

    public Optional<Administrador> findById(Long id) {
        return administradorRepository.findById(id);
    }

    public Administrador save(Administrador administrador) {
        return administradorRepository.save(administrador);
    }

    public void deleteById(Long id) {
        administradorRepository.deleteById(id);
    }

    public Optional<Administrador> findByEmail(String email) {
        return administradorRepository.findByEmail(email);
    }

    public Optional<Administrador> findByNombre(String nombre) {
        return administradorRepository.findByNombre(nombre);
    }
}