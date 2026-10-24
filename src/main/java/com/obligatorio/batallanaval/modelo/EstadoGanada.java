package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoGanada extends EstadoBatalla {

    public EstadoGanada(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.GANADA);
    }

    @Override
    public void enCombate() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ganada, no se puede volver a combate");
    }

    @Override
    public void finalizarComoGanada() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está ganada");
    }

    @Override
    public void finalizarComoPerdida() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está ganada");
    }
}
