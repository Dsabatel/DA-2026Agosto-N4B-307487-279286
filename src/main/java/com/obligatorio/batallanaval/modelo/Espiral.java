package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Espiral extends Tactica {

    private static final int[] DX = { 1, 0, -1, 0 };
    private static final int[] DY = { 0, -1, 0, 1 };

    private List<Celda> recorrido;

    @Override
    public Celda obtenerPosicionProximoDisparo(Oceano oceanoObjetivo, Celda ultimaPosicion)
            throws IngresoInvalidoException {
        if (recorrido == null) {
            recorrido = generarRecorrido(oceanoObjetivo);
        }
        if (ultimaPosicion == null) {
            return recorrido.get(0);
        }
        int indice = recorrido.indexOf(ultimaPosicion);
        return recorrido.get(indice + 1);
    }

    private List<Celda> generarRecorrido(Oceano oceano) throws IngresoInvalidoException {
        int ancho = oceano.getAnchoOceano();
        int alto = oceano.getAltoOceano();
        int x = ancho / 2;
        int y = alto / 2;
        List<Celda> celdas = new ArrayList<>();
        celdas.add(oceano.getCelda(y, x));

        int largo = 1;
        int direccion = 0;
        while (celdas.size() < ancho * alto) {
            for (int repeticion = 0; repeticion < 2; repeticion++) {
                for (int paso = 0; paso < largo; paso++) {
                    x += DX[direccion];
                    y += DY[direccion];
                    if (oceano.estaDentro(y, x)) {
                        celdas.add(oceano.getCelda(y, x));
                    }
                }
                direccion = (direccion + 1) % 4;
            }
            largo++;
        }
        return celdas;
    }

}
