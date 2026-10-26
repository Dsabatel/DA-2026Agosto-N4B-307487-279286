package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoEnCombate extends EstadoBatalla {

    public EstadoEnCombate(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.COMBATE);
    }

    @Override
    public void enCombate() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está en combate");
    }

    @Override
    public void finalizarComoGanada() {
        getBatalla().cambiarEstado(new EstadoGanada(getBatalla()));
    }

    @Override
    public void finalizarComoPerdida() {
        getBatalla().cambiarEstado(new EstadoPerdida(getBatalla()));
    }

}
