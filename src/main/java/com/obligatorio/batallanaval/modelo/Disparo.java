package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Disparo {

    private Celda celda;

    private Barco barcoHundido;

    public Disparo(Celda celda) throws IngresoInvalidoException {
        this.celda = celda;
        this.celda.setDisparo(this);
    }

    void setBarcoHundido(Barco barco) {
        this.barcoHundido = barco;
    }

    public Celda getCelda() {
        return celda;
    }

    public Barco getBarcoHundido() {
        return barcoHundido;
    }

    public void validar() throws IngresoInvalidoException {
        validarCelda();
    }

    private void validarCelda() throws IngresoInvalidoException {
        if (celda == null) {
            throw new IngresoInvalidoException("Disparo inválido, celda no puede ser null");
        }
    }

}
