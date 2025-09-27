package com.exe.flowfit.controller;

import com.exe.flowfit.Entity.Entrenador;
import com.exe.flowfit.service.EntrenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/entrenadores")
@CrossOrigin(origins = "*")
public class EntrenadorController {

    @Autowired
    private EntrenadorService entrenadorService;

    @GetMapping
    public ResponseEntity<List<Entrenador>> getAllEntrenadores() {
        List<Entrenador> entrenadores = entrenadorService.findAll();
        return ResponseEntity.ok(entrenadores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entrenador> getEntrenadorById(@PathVariable Long id) {
        Optional<Entrenador> entrenador = entrenadorService.findById(id);
        return entrenador.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Entrenador> createEntrenador(@RequestBody Entrenador entrenador) {
        try {
            Entrenador nuevoEntrenador = entrenadorService.save(entrenador);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEntrenador);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entrenador> updateEntrenador(@PathVariable Long id, @RequestBody Entrenador entrenador) {
        Optional<Entrenador> entrenadorExistente = entrenadorService.findById(id);
        if (entrenadorExistente.isPresent()) {
            entrenador.setId(id);
            Entrenador entrenadorActualizado = entrenadorService.save(entrenador);
            return ResponseEntity.ok(entrenadorActualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntrenador(@PathVariable Long id) {
        Optional<Entrenador> entrenador = entrenadorService.findById(id);
        if (entrenador.isPresent()) {
            entrenadorService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Entrenador>> getEntrenadoresByEstado(@PathVariable String estado) {
        List<Entrenador> entrenadores = entrenadorService.findByEstado(estado);
        return ResponseEntity.ok(entrenadores);
    }

    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Entrenador>> getEntrenadoresByEspecialidad(@PathVariable String especialidad) {
        List<Entrenador> entrenadores = entrenadorService.findByEspecialidad(especialidad);
        return ResponseEntity.ok(entrenadores);
    }
}