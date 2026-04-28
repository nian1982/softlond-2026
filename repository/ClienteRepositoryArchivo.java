package repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import models.Cliente;
import readers.ClienteReader;

public class ClienteRepositoryArchivo implements ClienteRepository {

    private final Map<String, Cliente> clientesPorNombre;

    public ClienteRepositoryArchivo() {
        this.clientesPorNombre = new LinkedHashMap<>();

        for (Cliente cliente : ClienteReader.readAll()) {
            clientesPorNombre.put(cliente.getNombre(), cliente);
        }
    }

    @Override
    public List<Cliente> findAll() {
        return List.copyOf(clientesPorNombre.values());
    }

    @Override
    public Optional<Cliente> findById(String id) {
        return Optional.ofNullable(clientesPorNombre.get(id));
    }

    @Override
    public Optional<Cliente> findByNombre(String nombre) {
        return findById(nombre);
    }
}
