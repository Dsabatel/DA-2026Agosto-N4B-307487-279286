package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoEnPreparacion extends EstadoBatalla {

    public EstadoEnPreparacion(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.PREPARACION);
    }

    @Override
    public void enCombate() {
        getBatalla().cambiarEstado(new EstadoEnCombate(getBatalla()));
    }

    @Override
    public void finalizarComoGanada() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en preparación, no es posible finalizar");
    }

    @Override
    public void finalizarComoPerdida() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en preparación, no es posible finalizar");
    }

}
