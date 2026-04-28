package service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import models.Producto;

public interface ProductoService {

    List<Producto> obtenerProductos();

    Optional<Producto> buscarPorNombre(String nombre);

    BigDecimal obtenerPrecioPorNombre(String nombre);
}
