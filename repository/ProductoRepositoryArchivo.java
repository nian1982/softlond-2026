package repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import models.Producto;
import readers.FileReader;
import readers.ProductoReader;

public class ProductoRepositoryArchivo implements ProductoRepository {

    private final Map<String, Producto> productosPorNombre;

    public ProductoRepositoryArchivo() {
        this.productosPorNombre = FileReader.readAsMap(
                "data/productos.jsonl",
                ProductoReader::toProducto,
                Producto::nombre);
    }

    @Override
    public List<Producto> findAll() {
        return List.copyOf(productosPorNombre.values());
    }

    @Override
    public Optional<Producto> findById(String id) {
        return Optional.ofNullable(productosPorNombre.get(id));
    }

    @Override
    public Optional<Producto> findByNombre(String nombre) {
        String nombreNormalizado = nombre == null ? "" : nombre.trim().toUpperCase();

        if (nombreNormalizado.isEmpty()) {
            return Optional.empty();
        }

        return productosPorNombre.values().stream()
                .filter(producto -> producto.nombre().trim().toUpperCase().contains(nombreNormalizado))
                .findFirst();
    }
}
