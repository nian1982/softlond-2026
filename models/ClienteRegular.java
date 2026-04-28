package models;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ClienteRegular extends Cliente {

    public ClienteRegular(String nombre, Boolean isPremium) {
        super(nombre, false);
    }

    @Override
    public BigDecimal reglasDescuento(BigDecimal valor) {
        BigDecimal porcentaje = new BigDecimal("0.10");
        return valor == null ? BigDecimal.ZERO : valor.multiply(porcentaje).setScale(2, RoundingMode.HALF_UP);
    }

}
