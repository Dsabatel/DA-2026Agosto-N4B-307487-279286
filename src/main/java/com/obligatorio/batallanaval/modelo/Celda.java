package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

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

    void setBarco(Barco barco) {
        this.barco = barco;
    }

    public void validar() throws IngresoInvalidoException {
        validarXY();
    }

    private void validarXY() throws IngresoInvalidoException {
        if (x < 0 || y < 0) {
            throw new IngresoInvalidoException("Celda inválida, x e y no pueden ser menores a 0");
        }
    }

    public void vincularDisparo(Disparo disparo2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'vincularDisparo'");
    }
}
