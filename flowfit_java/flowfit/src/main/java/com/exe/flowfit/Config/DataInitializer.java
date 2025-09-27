package com.exe.flowfit.config;

import com.exe.flowfit.Entity.Cliente;
import com.exe.flowfit.Entity.Entrenador;
import com.exe.flowfit.Entity.Ejercicio;
import com.exe.flowfit.Entity.Administrador;
import com.exe.flowfit.service.ClienteService;
import com.exe.flowfit.service.EntrenadorService;
import com.exe.flowfit.service.EjercicioService;
import com.exe.flowfit.service.AdministradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private EntrenadorService entrenadorService;

    @Autowired
    private EjercicioService ejercicioService;

    @Autowired
    private AdministradorService administradorService;

    @Override
    public void run(String... args) throws Exception {
        // Solo insertar datos si no existen
        if (entrenadorService.findAll().isEmpty()) {
            initializeData();
        }
    }

    private void initializeData() {
        // Crear entrenadores de ejemplo
        Entrenador entrenador1 = new Entrenador("Carlos", "Rodríguez", 30, "Colombia", "carlos@flowfit.com");
        entrenador1.setTelefono("+57 300 123 4567");
        entrenador1.setEspecialidades("Fuerza, Musculación");
        entrenador1.setAnosExperiencia(5);
        entrenadorService.save(entrenador1);

        Entrenador entrenador2 = new Entrenador("Ana", "Martínez", 28, "Colombia", "ana@flowfit.com");
        entrenador2.setTelefono("+57 301 234 5678");
        entrenador2.setEspecialidades("Cardio, Yoga, Pilates");
        entrenador2.setAnosExperiencia(3);
        entrenadorService.save(entrenador2);

        Entrenador entrenador3 = new Entrenador("Miguel", "López", 35, "Colombia", "miguel@flowfit.com");
        entrenador3.setTelefono("+57 302 345 6789");
        entrenador3.setEspecialidades("CrossFit, Funcional");
        entrenador3.setAnosExperiencia(8);
        entrenadorService.save(entrenador3);

        // Crear clientes de ejemplo
        Cliente cliente1 = new Cliente("Laura", "González", "laura@gmail.com", 25);
        cliente1.setTelefono("+57 310 111 2222");
        cliente1.setGenero("F");
        cliente1.setPeso(60.5);
        cliente1.setAltura(1.65);
        cliente1.setEntrenador(entrenador1);
        clienteService.save(cliente1);

        Cliente cliente2 = new Cliente("Juan", "Pérez", "juan@gmail.com", 32);
        cliente2.setTelefono("+57 311 333 4444");
        cliente2.setGenero("M");
        cliente2.setPeso(75.0);
        cliente2.setAltura(1.78);
        cliente2.setEntrenador(entrenador2);
        clienteService.save(cliente2);

        Cliente cliente3 = new Cliente("María", "Silva", "maria@gmail.com", 28);
        cliente3.setTelefono("+57 312 555 6666");
        cliente3.setGenero("F");
        cliente3.setPeso(58.2);
        cliente3.setAltura(1.62);
        cliente3.setEntrenador(entrenador3);
        clienteService.save(cliente3);

        Cliente cliente4 = new Cliente("Roberto", "Jiménez", "roberto@gmail.com", 40);
        cliente4.setTelefono("+57 313 777 8888");
        cliente4.setGenero("M");
        cliente4.setPeso(82.5);
        cliente4.setAltura(1.75);
        cliente4.setEntrenador(entrenador1);
        clienteService.save(cliente4);

        Cliente cliente5 = new Cliente("Sofia", "Ramírez", "sofia@gmail.com", 22);
        cliente5.setTelefono("+57 314 999 0000");
        cliente5.setGenero("F");
        cliente5.setPeso(55.0);
        cliente5.setAltura(1.60);
        cliente5.setEstadoMembresia("INACTIVO");
        clienteService.save(cliente5);

        // Crear ejercicios de ejemplo
        Ejercicio ejercicio1 = new Ejercicio("Press de Banca", "Ejercicio básico para pecho y tríceps", "Pecho",
                "FUERZA");
        ejercicio1.setNivelDificultad("INTERMEDIO");
        ejercicio1.setEquipamientoNecesario("Barra, Discos, Banco");
        ejercicio1.setInstrucciones("Acostado en el banco, bajar la barra al pecho y empujar hacia arriba");
        ejercicio1.setCaloriasPorMinuto(8.5);
        ejercicioService.save(ejercicio1);

        Ejercicio ejercicio2 = new Ejercicio("Sentadillas", "Ejercicio fundamental para piernas y glúteos", "Piernas",
                "FUERZA");
        ejercicio2.setNivelDificultad("PRINCIPIANTE");
        ejercicio2.setEquipamientoNecesario("Peso corporal o barra");
        ejercicio2.setInstrucciones("Bajar como si fueras a sentarte, mantener la espalda recta");
        ejercicio2.setCaloriasPorMinuto(7.0);
        ejercicioService.save(ejercicio2);

        Ejercicio ejercicio3 = new Ejercicio("Burpees", "Ejercicio de cuerpo completo de alta intensidad",
                "Cuerpo Completo", "CARDIO");
        ejercicio3.setNivelDificultad("AVANZADO");
        ejercicio3.setEquipamientoNecesario("Ninguno");
        ejercicio3.setInstrucciones("Plancha, salto hacia adelante, salto vertical con brazos arriba");
        ejercicio3.setCaloriasPorMinuto(12.0);
        ejercicioService.save(ejercicio3);

        Ejercicio ejercicio4 = new Ejercicio("Plancha", "Ejercicio isométrico para core", "Core", "FUERZA");
        ejercicio4.setNivelDificultad("PRINCIPIANTE");
        ejercicio4.setEquipamientoNecesario("Ninguno");
        ejercicio4.setInstrucciones("Mantener posición de plancha con cuerpo recto");
        ejercicio4.setCaloriasPorMinuto(4.5);
        ejercicioService.save(ejercicio4);

        // Crear administrador de ejemplo
        Administrador admin = new Administrador("Admin", "Principal", "admin@flowfit.com", 35, "Colombia");
        admin.setTelefono("+57 320 000 0000");
        admin.setRol("SUPER_ADMIN");
        administradorService.save(admin);

        System.out.println("✅ Datos de ejemplo creados exitosamente:");
        System.out.println("   📊 3 Entrenadores");
        System.out.println("   👥 5 Clientes");
        System.out.println("   💪 4 Ejercicios");
        System.out.println("   👨‍💼 1 Administrador");
        System.out.println("");
        System.out.println("🚀 ¡Aplicación FlowFit lista!");
        System.out.println("📱 Abre: http://localhost:8080");
    }
}