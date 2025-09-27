package com.exe.flowfit.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "administradores")
public class Administrador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 15)
    private String telefono;

    @Column(nullable = false)
    private int edad;

    @Column(length = 50)
    private String nacionalidad;

    @Column(length = 20)
    private String rol; // SUPER_ADMIN, ADMIN

    // Constructor personalizado sin ID
    public Administrador(String nombre, String apellido, String email, int edad, String nacionalidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.rol = "ADMIN";
    }
}