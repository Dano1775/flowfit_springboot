package com.exe.flowfit.repository;

import com.exe.flowfit.Entity.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {

    List<Ejercicio> findByCategoria(String categoria);

    List<Ejercicio> findByGrupoMuscular(String grupoMuscular);

    List<Ejercicio> findByNivelDificultad(String nivelDificultad);

    List<Ejercicio> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT e FROM Ejercicio e WHERE e.categoria = :categoria AND e.nivelDificultad = :nivel")
    List<Ejercicio> findByCategoriaAndNivel(String categoria, String nivel);
}