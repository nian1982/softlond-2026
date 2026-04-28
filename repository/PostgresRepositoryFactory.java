package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgresRepositoryFactory implements RepositoryFactory {

    private final String url;
    private final String user;
    private final String password;

    public PostgresRepositoryFactory(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    @Override
    public ClienteRepository crearClienteRepository() {
        return new ClienteRepositoryPostgres(crearConexion());
    }

    @Override
    public ProductoRepository crearProductoRepository() {
        return new ProductoRepositoryPostgres(crearConexion());
    }

    private Connection crearConexion() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException exception) {
            throw new RuntimeException("No fue posible conectar con PostgreSQL", exception);
        }
    }
}
