package com.exe.flowfit.service;

import com.exe.flowfit.Entity.Ejercicio;
import com.exe.flowfit.repository.EjercicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EjercicioService {

    @Autowired
    private EjercicioRepository ejercicioRepository;

    public List<Ejercicio> findAll() {
        return ejercicioRepository.findAll();
    }

    public Optional<Ejercicio> findById(Long id) {
        return ejercicioRepository.findById(id);
    }

    public Ejercicio save(Ejercicio ejercicio) {
        return ejercicioRepository.save(ejercicio);
    }

    public void deleteById(Long id) {
        ejercicioRepository.deleteById(id);
    }

    public List<Ejercicio> findByCategoria(String categoria) {
        return ejercicioRepository.findByCategoria(categoria);
    }

    public List<Ejercicio> findByGrupoMuscular(String grupoMuscular) {
        return ejercicioRepository.findByGrupoMuscular(grupoMuscular);
    }

    public List<Ejercicio> findByNivelDificultad(String nivelDificultad) {
        return ejercicioRepository.findByNivelDificultad(nivelDificultad);
    }

    public List<Ejercicio> buscarPorNombre(String nombre) {
        return ejercicioRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Ejercicio> findByCategoriaAndNivel(String categoria, String nivel) {
        return ejercicioRepository.findByCategoriaAndNivel(categoria, nivel);
    }
}