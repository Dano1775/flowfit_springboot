package com.exe.flowfit.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "entrenadores")
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 100)
    private String apellido;

    @Column(nullable = false)
    private int edad;

    @Column(length = 50)
    private String nacionalidad;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column(length = 15)
    private String telefono;

    @Column(columnDefinition = "TEXT")
    private String especialidades; // Fuerza, Cardio, Yoga, etc.

    @Column(name = "anos_experiencia")
    private Integer anosExperiencia;

    @Column(name = "fecha_contratacion")
    private LocalDateTime fechaContratacion;

    @Column(length = 20)
    private String estado; // ACTIVO, INACTIVO, VACACIONES

    // Constructor personalizado sin ID
    public Entrenador(String nombre, String apellido, int edad, String nacionalidad, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.email = email;
        this.fechaContratacion = LocalDateTime.now();
        this.estado = "ACTIVO";
    }
}