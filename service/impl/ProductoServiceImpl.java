package service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import exceptions.NombreProductoInvalidoException;
import exceptions.ProductoNoEncontradoException;
import models.Producto;
import repository.ProductoRepository;
import service.ProductoService;

public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> obtenerProductos() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> buscarPorNombre(String nombre) {
        String nombreNormalizado = nombre == null ? "" : nombre.trim();

        if (nombreNormalizado.isEmpty()) {
            throw new NombreProductoInvalidoException();
        }

        return Optional.of(productoRepository.findByNombre(nombreNormalizado)
                .orElseThrow(() -> new ProductoNoEncontradoException(nombreNormalizado)));
    }

    @Override
    public BigDecimal obtenerPrecioPorNombre(String nombre) {
        return buscarPorNombre(nombre)
                .map(Producto::precio)
                .orElse(BigDecimal.ZERO);
    }
}
