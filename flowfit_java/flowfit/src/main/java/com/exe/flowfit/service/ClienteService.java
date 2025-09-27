package com.exe.flowfit.service;

import com.exe.flowfit.Entity.Cliente;
import com.exe.flowfit.Entity.Entrenador;
import com.exe.flowfit.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }

    public Optional<Cliente> findByEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    public List<Cliente> findByEstadoMembresia(String estado) {
        return clienteRepository.findByEstadoMembresia(estado);
    }

    public List<Cliente> findByEntrenador(Long entrenadorId) {
        return clienteRepository.findByEntrenadorId(entrenadorId);
    }

    public List<Cliente> buscarPorNombre(String nombre) {
        return clienteRepository.findByNombreOrApellidoContaining(nombre, nombre);
    }

    public Cliente asignarEntrenador(Long clienteId, Entrenador entrenador) {
        Optional<Cliente> clienteOpt = clienteRepository.findById(clienteId);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            cliente.setEntrenador(entrenador);
            return clienteRepository.save(cliente);
        }
        throw new RuntimeException("Cliente no encontrado");
    }

    public Long contarClientesActivos() {
        return clienteRepository.countClientesActivos();
    }
}