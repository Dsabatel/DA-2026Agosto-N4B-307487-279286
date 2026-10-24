package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoPerdida extends EstadoBatalla {

    public EstadoPerdida(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.PERDIDA);
    }

    @Override
    public void enCombate() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla perdida, no se puede volver a combate");
    }

    @Override
    public void finalizarComoGanada() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está perdida");
    }

    @Override
    public void finalizarComoPerdida() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está perdida");
    }
}
