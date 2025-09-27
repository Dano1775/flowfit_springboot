package com.exe.flowfit.service;

import com.exe.flowfit.Entity.Entrenador;
import com.exe.flowfit.repository.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    public List<Entrenador> findAll() {
        return entrenadorRepository.findAll();
    }

    public Optional<Entrenador> findById(Long id) {
        return entrenadorRepository.findById(id);
    }

    public Entrenador save(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    public void deleteById(Long id) {
        entrenadorRepository.deleteById(id);
    }

    public Optional<Entrenador> findByEmail(String email) {
        return entrenadorRepository.findByEmail(email);
    }

    public List<Entrenador> findByEstado(String estado) {
        return entrenadorRepository.findByEstado(estado);
    }

    public List<Entrenador> findByEspecialidad(String especialidad) {
        return entrenadorRepository.findByEspecialidadesContaining(especialidad);
    }

    public List<Entrenador> findByExperienciaMinima(Integer experiencia) {
        return entrenadorRepository.findByExperienciaMinima(experiencia);
    }
}