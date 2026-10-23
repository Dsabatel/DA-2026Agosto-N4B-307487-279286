package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoFinalizada extends EstadoBatalla {

    public EstadoFinalizada(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.FINALIZADA);
    }

    @Override
    public void enCombate() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla finalizada, no se puede camiar a enCombate");
    }

    @Override
    public void finalizar() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está finalizada");
    }

}
