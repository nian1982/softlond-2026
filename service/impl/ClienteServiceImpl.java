package service.impl;

import java.util.List;
import java.util.Optional;

import exceptions.ClienteNoEncontradoException;
import exceptions.NombreClienteInvalidoException;
import models.Cliente;
import repository.ClienteRepository;
import service.ClienteService;

public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> obtenerClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorNombre(String nombre) {
        String nombreNormalizado = nombre == null ? "" : nombre.trim();

        if (nombreNormalizado.isEmpty()) {
            throw new NombreClienteInvalidoException();
        }

        return clienteRepository.findByNombre(nombreNormalizado)
                .orElseThrow(() -> new ClienteNoEncontradoException(nombreNormalizado));
    }
}
