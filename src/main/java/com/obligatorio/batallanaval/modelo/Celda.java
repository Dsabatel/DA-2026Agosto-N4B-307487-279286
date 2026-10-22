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

    public Barco getBarco() {
        return barco;
    }

    public Disparo getDisparo() {
        return disparo;
    }

    public void validar() throws IngresoInvalidoException {
        validarXY();
    }

    private void validarXY() throws IngresoInvalidoException {
        if (x < 0 || y < 0) {
            throw new IngresoInvalidoException("Celda inválida, x e y no pueden ser menores a 0");
        }
    }

}
