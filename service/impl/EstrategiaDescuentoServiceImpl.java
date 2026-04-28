package service.impl;

import models.Cliente;
import service.EstrategiaDescuento;
import service.EstrategiaTipoDescuento;

public class EstrategiaDescuentoServiceImpl implements EstrategiaTipoDescuento {

    @Override
    public EstrategiaDescuento tipoDescuento(Cliente cliente) {
        return Boolean.TRUE.equals(cliente.getIsPremium()) 
                    ? new DescuentoPremium()
                    : new DescuentoRegular();
    }

}
