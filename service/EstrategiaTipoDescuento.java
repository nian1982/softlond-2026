package service;

import models.Cliente;

public interface EstrategiaTipoDescuento {
    EstrategiaDescuento tipoDescuento(Cliente cliente);
}
