package service;

import java.util.List;
import java.util.Optional;

import models.Cliente;

public interface ClienteService {

    List<Cliente> obtenerClientes();

    Cliente buscarPorNombre(String nombre);
}
