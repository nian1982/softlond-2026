package repository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import models.Producto;

public class ProductoRepositoryPostgres implements ProductoRepository {

    private final Connection connection;

    public ProductoRepositoryPostgres(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Producto> findAll() {
        String sql = "SELECT nombre, precio FROM productos ORDER BY nombre";
        List<Producto> productos = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String nombre = resultSet.getString("nombre");
                BigDecimal precio = resultSet.getBigDecimal("precio");
                productos.add(new Producto(nombre, precio));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Error consultando productos en PostgreSQL", exception);
        }

        return List.copyOf(productos);
    }

    @Override
    public Optional<Producto> findById(String id) {
        return findByNombre(id);
    }

    @Override
    public Optional<Producto> findByNombre(String nombre) {
        String sql = """
                SELECT nombre, precio
                FROM productos
                WHERE UPPER(nombre) LIKE UPPER(?)
                ORDER BY nombre
                LIMIT 1
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + nombre + "%");

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }

                String nombreProducto = resultSet.getString("nombre");
                BigDecimal precio = resultSet.getBigDecimal("precio");

                return Optional.of(new Producto(nombreProducto, precio));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Error consultando productos en PostgreSQL", exception);
        }
    }
}
