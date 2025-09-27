package com.exe.flowfit.repository;

import com.exe.flowfit.Entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByEmail(String email);

    List<Cliente> findByEstadoMembresia(String estadoMembresia);

    List<Cliente> findByEntrenadorId(Long entrenadorId);

    @Query("SELECT c FROM Cliente c WHERE c.nombre LIKE %:nombre% OR c.apellido LIKE %:apellido%")
    List<Cliente> findByNombreOrApellidoContaining(@Param("nombre") String nombre, @Param("apellido") String apellido);

    @Query("SELECT COUNT(c) FROM Cliente c WHERE c.estadoMembresia = 'ACTIVO'")
    Long countClientesActivos();
}