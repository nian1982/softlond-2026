package service;

import models.Pedido;

public interface PedidoService {

    Pedido crearPedido(String nombreCliente, String nombreProducto);
}
