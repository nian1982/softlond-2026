package repository;

public class ArchivoRepositoryFactory implements RepositoryFactory {

    @Override
    public ClienteRepository crearClienteRepository() {
        return new ClienteRepositoryArchivo();
    }

    @Override
    public ProductoRepository crearProductoRepository() {
        return new ProductoRepositoryArchivo();
    }
}
