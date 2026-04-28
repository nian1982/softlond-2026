package service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;

import service.EstrategiaDescuento;

public class DescuentoRegular implements EstrategiaDescuento {

    @Override
    public BigDecimal reglasDescuento(BigDecimal valor) {
        return valor == null ? BigDecimal.ZERO : valor.multiply(new BigDecimal(0.10)).setScale(2, RoundingMode.HALF_UP);
    }

}
