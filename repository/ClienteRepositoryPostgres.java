package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import models.Cliente;
import models.ClientePremium;
import models.ClienteRegular;

public class ClienteRepositoryPostgres implements ClienteRepository {

    private final Connection connection;

    public ClienteRepositoryPostgres(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Cliente> findAll() {
        String sql = "SELECT nombre, is_premium FROM clientes ORDER BY nombre";
        List<Cliente> clientes = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String nombre = resultSet.getString("nombre");
                boolean isPremium = resultSet.getBoolean("is_premium");
                Cliente cliente = isPremium
                        ? new ClientePremium(nombre, true)
                        : new ClienteRegular(nombre, false);
                clientes.add(cliente);
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Error consultando clientes en PostgreSQL", exception);
        }

        return List.copyOf(clientes);
    }

    @Override
    public Optional<Cliente> findById(String id) {
        return findByNombre(id);
    }

    @Override
    public Optional<Cliente> findByNombre(String nombre) {
        String sql = "SELECT nombre, is_premium FROM clientes WHERE nombre = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, nombre);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }

                String nombreCliente = resultSet.getString("nombre");
                boolean isPremium = resultSet.getBoolean("is_premium");
                Cliente cliente = isPremium
                        ? new ClientePremium(nombreCliente, true)
                        : new ClienteRegular(nombreCliente, false);

                return Optional.of(cliente);
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Error consultando clientes en PostgreSQL", exception);
        }
    }
}
