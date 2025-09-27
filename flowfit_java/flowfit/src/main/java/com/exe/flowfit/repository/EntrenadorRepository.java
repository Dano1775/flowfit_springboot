package com.exe.flowfit.repository;

import com.exe.flowfit.Entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

    Optional<Entrenador> findByEmail(String email);

    List<Entrenador> findByEstado(String estado);

    List<Entrenador> findByEspecialidadesContaining(String especialidad);

    @Query("SELECT e FROM Entrenador e WHERE e.anosExperiencia >= :experiencia")
    List<Entrenador> findByExperienciaMinima(Integer experiencia);
}