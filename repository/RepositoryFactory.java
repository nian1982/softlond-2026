package repository;

public interface RepositoryFactory {

    ClienteRepository crearClienteRepository();

    ProductoRepository crearProductoRepository();
}
