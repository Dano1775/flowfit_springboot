package controller;

import Entity.Cliente;
import Entity.Entrenador;
import service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<Cliente>> getAllClientes() {
        List<Cliente> clientes = clienteService.findAll();
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteService.findById(id);
        return cliente.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente) {
        Cliente nuevoCliente = clienteService.save(cliente);
        return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> updateCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
        Optional<Cliente> clienteExistente = clienteService.findById(id);
        if (clienteExistente.isPresent()) {
            cliente.setId(id);
            Cliente clienteActualizado = clienteService.save(cliente);
            return new ResponseEntity<>(clienteActualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteService.findById(id);
        if (cliente.isPresent()) {
            clienteService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cliente>> buscarClientes(@RequestParam String nombre) {
        List<Cliente> clientes = clienteService.buscarPorNombre(nombre);
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Cliente>> getClientesPorEstado(@PathVariable String estado) {
        List<Cliente> clientes = clienteService.findByEstadoMembresia(estado);
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }

    @GetMapping("/entrenador/{entrenadorId}")
    public ResponseEntity<List<Cliente>> getClientesPorEntrenador(@PathVariable Long entrenadorId) {
        List<Cliente> clientes = clienteService.findByEntrenador(entrenadorId);
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }

    @PutMapping("/{clienteId}/asignar-entrenador")
    public ResponseEntity<Cliente> asignarEntrenador(@PathVariable Long clienteId, @RequestBody Entrenador entrenador) {
        try {
            Cliente cliente = clienteService.asignarEntrenador(clienteId, entrenador);
            return new ResponseEntity<>(cliente, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{clienteId}/estado")
    public ResponseEntity<Cliente> cambiarEstado(@PathVariable Long clienteId, @RequestParam String estado) {
        try {
            Cliente cliente = clienteService.cambiarEstadoMembresia(clienteId, estado);
            return new ResponseEntity<>(cliente, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/estadisticas/activos")
    public ResponseEntity<Long> contarClientesActivos() {
        Long count = clienteService.contarClientesActivos();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }
}