package models;

import java.math.BigDecimal;

public abstract class Cliente {

    private final String nombre;
    private final Boolean isPremium;

    public Cliente(String nombre, Boolean isPremium) {
        this.nombre = nombre;
        this.isPremium = isPremium;
    }

    public String getNombre() {
        return nombre;
    }

    public Boolean getIsPremium() {
        return isPremium;
    }

    public abstract BigDecimal reglasDescuento(BigDecimal valor);
}
