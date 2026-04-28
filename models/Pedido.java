package models;

import java.math.BigDecimal;

public record Pedido(
        Cliente cliente,
        Producto producto,
        BigDecimal descuento,
        BigDecimal total) {

    public String resumen() {
        return """
                ==========DETALLE==========
                Cliente: %s
                Producto: %s
                Precio base: %s
                Descuento: %s
                Total a pagar: %s
                ===========================
                """.formatted(
                cliente.getNombre(),
                producto.nombre(),
                producto.precio(),
                descuento,
                total);
    }
}
