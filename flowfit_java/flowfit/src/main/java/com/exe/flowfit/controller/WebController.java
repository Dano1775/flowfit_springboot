package com.exe.flowfit.controller;

import com.exe.flowfit.Entity.Cliente;
import com.exe.flowfit.Entity.Entrenador;
import com.exe.flowfit.Entity.Ejercicio;
import com.exe.flowfit.service.ClienteService;
import com.exe.flowfit.service.EntrenadorService;
import com.exe.flowfit.service.EjercicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class WebController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private EntrenadorService entrenadorService;
    
    @Autowired
    private EjercicioService ejercicioService;

    // Dashboard principal
    @GetMapping("/")
    public String dashboard(Model model) {
        // Estadísticas para el dashboard
        List<Cliente> clientes = clienteService.findAll();
        List<Entrenador> entrenadores = entrenadorService.findAll();
        List<Ejercicio> ejercicios = ejercicioService.findAll();
        Long clientesActivos = clienteService.contarClientesActivos();

        model.addAttribute("totalClientes", clientes.size());
        model.addAttribute("totalEntrenadores", entrenadores.size());
        model.addAttribute("totalEjercicios", ejercicios.size());
        model.addAttribute("clientesActivos", clientesActivos);
        model.addAttribute("clientesInactivos", clientes.size() - clientesActivos);

        // Últimos registros
        model.addAttribute("ultimosClientes", clientes.stream().limit(5).toList());
        model.addAttribute("ultimosEjercicios", ejercicios.stream().limit(5).toList());

        return "dashboard";
    }

    // === GESTIÓN DE CLIENTES ===

    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        List<Cliente> clientes = clienteService.findAll();
        model.addAttribute("clientes", clientes);
        return "clientes/lista";
    }

    @GetMapping("/clientes/nuevo")
    public String nuevoCliente(Model model) {
        List<Entrenador> entrenadores = entrenadorService.findAll();
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("entrenadores", entrenadores);
        return "clientes/formulario";
    }

    @PostMapping("/clientes/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente, RedirectAttributes redirectAttributes) {
        try {
            clienteService.save(cliente);
            redirectAttributes.addFlashAttribute("mensaje", "Cliente guardado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al guardar cliente: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/clientes";
    }

    @GetMapping("/clientes/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Cliente> cliente = clienteService.findById(id);
        if (cliente.isPresent()) {
            List<Entrenador> entrenadores = entrenadorService.findAll();
            model.addAttribute("cliente", cliente.get());
            model.addAttribute("entrenadores", entrenadores);
            return "clientes/formulario";
        } else {
            redirectAttributes.addFlashAttribute("mensaje", "Cliente no encontrado");
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/clientes";
        }
    }

    @GetMapping("/clientes/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            clienteService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Cliente eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar cliente: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/clientes";
    }

    // === GESTIÓN DE ENTRENADORES ===

    @GetMapping("/entrenadores")
    public String listarEntrenadores(Model model) {
        List<Entrenador> entrenadores = entrenadorService.findAll();
        model.addAttribute("entrenadores", entrenadores);
        return "entrenadores/lista";
    }

    @GetMapping("/entrenadores/nuevo")
    public String nuevoEntrenador(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "entrenadores/formulario";
    }

    @PostMapping("/entrenadores/guardar")
    public String guardarEntrenador(@ModelAttribute Entrenador entrenador, RedirectAttributes redirectAttributes) {
        try {
            entrenadorService.save(entrenador);
            redirectAttributes.addFlashAttribute("mensaje", "Entrenador guardado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al guardar entrenador: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/entrenadores";
    }

    @GetMapping("/entrenadores/editar/{id}")
    public String editarEntrenador(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Entrenador> entrenador = entrenadorService.findById(id);
        if (entrenador.isPresent()) {
            model.addAttribute("entrenador", entrenador.get());
            return "entrenadores/formulario";
        } else {
            redirectAttributes.addFlashAttribute("mensaje", "Entrenador no encontrado");
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/entrenadores";
        }
    }

    @GetMapping("/entrenadores/eliminar/{id}")
    public String eliminarEntrenador(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            entrenadorService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Entrenador eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar entrenador: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/entrenadores";
    }

    // === EJERCICIOS ===

    @GetMapping("/ejercicios")
    public String listarEjercicios(Model model) {
        List<Ejercicio> ejercicios = ejercicioService.findAll();
        model.addAttribute("ejercicios", ejercicios);
        return "ejercicios/lista";
    }

    @GetMapping("/ejercicios/nuevo")
    public String nuevoEjercicio(Model model) {
        model.addAttribute("ejercicio", new Ejercicio());
        return "ejercicios/formulario";
    }

    @PostMapping("/ejercicios/guardar")
    public String guardarEjercicio(@ModelAttribute Ejercicio ejercicio, RedirectAttributes redirectAttributes) {
        try {
            ejercicioService.save(ejercicio);
            redirectAttributes.addFlashAttribute("mensaje", "Ejercicio guardado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al guardar ejercicio: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/ejercicios";
    }

    @GetMapping("/ejercicios/editar/{id}")
    public String editarEjercicio(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Ejercicio> ejercicio = ejercicioService.findById(id);
        if (ejercicio.isPresent()) {
            model.addAttribute("ejercicio", ejercicio.get());
            return "ejercicios/formulario";
        } else {
            redirectAttributes.addFlashAttribute("mensaje", "Ejercicio no encontrado");
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/ejercicios";
        }
    }

    @GetMapping("/ejercicios/eliminar/{id}")
    public String eliminarEjercicio(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ejercicioService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Ejercicio eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar ejercicio: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/ejercicios";
    }

    // === RUTINAS ===

    @GetMapping("/rutinas")
    public String listarRutinas(Model model) {
        // TODO: Implementar cuando tengas RutinaService
        model.addAttribute("mensaje", "Sección de rutinas en desarrollo");
        return "rutinas/lista";
    }
}