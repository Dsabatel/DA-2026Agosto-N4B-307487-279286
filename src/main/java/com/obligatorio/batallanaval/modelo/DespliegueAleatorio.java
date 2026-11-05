package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class DespliegueAleatorio implements EstrategiaDespliegue {
    @Override
    public void desplegar(Jugador jugador) throws IngresoInvalidoException {
        jugador.getOceano().desplegarFlotaAleatoriamente(
                jugador.getBarcosNoDesplegadosOrdenadosPorTamanioDesc());
    }
}
