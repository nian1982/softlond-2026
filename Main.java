import exceptions.ClienteNoEncontradoException;
import exceptions.NombreClienteInvalidoException;
import exceptions.NombreProductoInvalidoException;
import exceptions.ProductoNoEncontradoException;
import repository.ArchivoRepositoryFactory;
import repository.ClienteRepository;
import repository.ProductoRepository;
import repository.PostgresRepositoryFactory;
import repository.RepositoryFactory;
import service.ClienteService;
import service.EstrategiaTipoDescuento;
import service.PedidoService;
import service.ProductoService;
import service.impl.ClienteServiceImpl;
import service.impl.EstrategiaDescuentoServiceImpl;
import service.impl.PedidoServiceImpl;
import service.impl.ProductoServiceImpl;

public class Main {

    public static void main(String[] args) {
        RepositoryFactory repositoryFactory = crearRepositoryFactory();
        ClienteRepository clienteRepository = repositoryFactory.crearClienteRepository();
        ProductoRepository productoRepository = repositoryFactory.crearProductoRepository();
        ClienteService clienteService = new ClienteServiceImpl(clienteRepository);
        ProductoService productoService = new ProductoServiceImpl(productoRepository);
        EstrategiaTipoDescuento estrategiaDescuento = new EstrategiaDescuentoServiceImpl();
        PedidoService pedidoService = new PedidoServiceImpl(clienteService, productoService, estrategiaDescuento);

        String cliente = "Juan Perez";
        String producto = "audifo";
        try {
            System.out.println(pedidoService.crearPedido(cliente, producto).resumen());
        } catch (NombreClienteInvalidoException
                | ClienteNoEncontradoException
                | NombreProductoInvalidoException
                | ProductoNoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }

    private static RepositoryFactory crearRepositoryFactory() {
        String origenDatos = System.getenv().getOrDefault("DATA_SOURCE", "archivo").trim().toLowerCase();

        if ("postgres".equals(origenDatos)) {
            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (url == null || user == null || password == null) {
                throw new IllegalStateException(
                        "Para usar PostgreSQL debes definir DB_URL, DB_USER y DB_PASSWORD");
            }

            return new PostgresRepositoryFactory(url, user, password);
        }

        return new ArchivoRepositoryFactory();
    }
}
