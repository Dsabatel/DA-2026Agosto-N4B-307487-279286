package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Celda {

    private int x;
    private int y;
    private Barco barco;
    private Disparo disparo;

    public Celda(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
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
        validarXY();
    }

    private void validarXY() throws IngresoInvalidoException {
        if (x < 0 || y < 0) {
            throw new IngresoInvalidoException("Celda inválida, x e y no pueden ser menores a 0");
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
