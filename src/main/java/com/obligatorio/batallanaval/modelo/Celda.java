package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Celda {

    private int fila;
    private int columna;
    private Barco barco;
    private Disparo disparo;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    Barco getBarco() {
        return barco;
    }

    public void setDisparo(Disparo disparo) throws IngresoInvalidoException {
        if (fueDisparada()) {
            throw new IngresoInvalidoException("La celda ya fue disparada");
        }
        this.disparo = disparo;
        if (tieneBarco()) {
            resolverSiSeHundioElBarco();
        }
    }

    private void resolverSiSeHundioElBarco() {
        if (barco.estaHundido()) {
            disparo.setBarcoHundido(barco);
        }
    }

    public void validar() throws IngresoInvalidoException {
        validarFilaColumna();
    }

    private void validarFilaColumna() throws IngresoInvalidoException {
        if (fila < 0 || columna < 0) {
            throw new IngresoInvalidoException("Celda inválida, fila y columna no pueden ser menores a 0");
        }
    }

    void ubicarBarco(Barco barco) {
        this.barco = barco;
        barco.agregarCelda(this);
    }

    void quitarBarco() {
        if (barco != null) {
            barco.quitarCelda(this);
            barco = null;
        }
    }

    public boolean tieneBarco() {
        return barco != null;
    }

    public boolean fueDisparada() {
        return disparo != null;
    }

    public boolean esAgua() {
        return fueDisparada() && !tieneBarco();
    }

    public boolean esImpacto() {
        return fueDisparada() && tieneBarco();
    }

    public boolean esBarcoSano() {
        return !fueDisparada() && tieneBarco();
    }

}
