package com.obligatorio.batallanaval.modelo;

public class UbicacionBarco {

    private final int fila;
    private final int columna;
    private final Orientacion orientacion;

    public UbicacionBarco(int fila, int columna, Orientacion orientacion) {
        this.fila = fila;
        this.columna = columna;
        this.orientacion = orientacion;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }
}
