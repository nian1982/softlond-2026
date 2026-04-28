package service.impl;

import java.math.BigDecimal;

import models.Cliente;
import models.Pedido;
import models.Producto;
import service.ClienteService;
import service.EstrategiaDescuento;
import service.EstrategiaTipoDescuento;
import service.PedidoService;
import service.ProductoService;

public class PedidoServiceImpl implements PedidoService {

    private final ClienteService clienteService;
    private final ProductoService productoService;
    private final EstrategiaTipoDescuento estrategiaTipoDescuento;

    public PedidoServiceImpl(ClienteService clienteService, ProductoService productoService, EstrategiaTipoDescuento estrategiaTipoDescuento) {
        this.clienteService = clienteService;
        this.productoService = productoService;
        this.estrategiaTipoDescuento = estrategiaTipoDescuento;
    }

    @Override
    public Pedido crearPedido(String nombreCliente, String nombreProducto) {
        Cliente cliente = clienteService.buscarPorNombre(nombreCliente);
        Producto producto = productoService.buscarPorNombre(nombreProducto).orElseThrow();
        BigDecimal precio = productoService.obtenerPrecioPorNombre(nombreProducto);

        // BigDecimal descuento = cliente.reglasDescuento(producto.precio());
        EstrategiaDescuento estrategiaDescuento = estrategiaTipoDescuento.tipoDescuento(cliente);
        BigDecimal descuento = estrategiaDescuento.reglasDescuento(precio);
        BigDecimal total = producto.precio().subtract(descuento);

        return new Pedido(cliente, producto, descuento, total);
    }
}
// Cliente cliente = clienteService.buscarPorNombre(nombreCliente).orElseThrow();
//           Producto producto = productoService.buscarPorNombre(nombreProducto).orElseThrow();

//           EstrategiaDescuento estrategia = estrategiaResolver.resolver(cliente);
//           BigDecimal descuento = estrategia.calcular(producto.precio());
//           BigDecimal total = producto.precio().subtract(descuento);

//           return new Pedido(cliente, producto, descuento, total);