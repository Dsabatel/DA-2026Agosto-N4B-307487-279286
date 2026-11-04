package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Secuencial extends Tactica {

    @Override
    public Celda obtenerPosicionProximoDisparo(Oceano oceanoObjetivo, Celda ultimaPosicion)
            throws IngresoInvalidoException {
        if (ultimaPosicion == null) {
            return oceanoObjetivo.getCelda(0, 0);
        }
        int fila = ultimaPosicion.getFila();
        int columna = ultimaPosicion.getColumna() + 1;
        if (columna == oceanoObjetivo.getAnchoOceano()) {
            columna = 0;
            fila++;
        }
        return oceanoObjetivo.getCelda(fila, columna);
    }

}
