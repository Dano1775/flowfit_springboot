package com.exe.flowfit.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ejercicios")
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "grupo_muscular", length = 50)
    private String grupoMuscular;

    @Column(length = 50)
    private String categoria; // FUERZA, CARDIO, FLEXIBILIDAD, etc.

    @Column(name = "nivel_dificultad", length = 20)
    private String nivelDificultad; // PRINCIPIANTE, INTERMEDIO, AVANZADO

    @Column(name = "equipamiento_necesario", length = 100)
    private String equipamientoNecesario;

    @Column(columnDefinition = "TEXT")
    private String instrucciones;

    @Column(name = "calorias_por_minuto")
    private Double caloriasPorMinuto;

    // Constructor personalizado
    public Ejercicio(String nombre, String descripcion, String grupoMuscular, String categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.grupoMuscular = grupoMuscular;
        this.categoria = categoria;
        this.nivelDificultad = "PRINCIPIANTE";
    }
}