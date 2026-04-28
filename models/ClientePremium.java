package models;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ClientePremium extends Cliente {

    public ClientePremium(String nombre, Boolean isPremium) {
        super(nombre, true);
    }

    @Override
    public BigDecimal reglasDescuento(BigDecimal valor) {
        BigDecimal porcentaje = new BigDecimal("0.20");
        return valor == null ? BigDecimal.ZERO : valor.multiply(porcentaje).setScale(2, RoundingMode.HALF_UP);
    }
}
