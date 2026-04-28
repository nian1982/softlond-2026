package repository;

import java.util.Optional;

import models.Cliente;

public interface ClienteRepository extends FileRepository<Cliente, String> {

    // Optional<Cliente> findByNombre(String nombre);
}
