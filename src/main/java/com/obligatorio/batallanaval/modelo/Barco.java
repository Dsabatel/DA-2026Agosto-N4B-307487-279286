package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

public class Barco {
    private boolean hundido;
    private int golpes;
    private CategoriaBarco categoriaBarco;

    public Barco(String barco) {
        categoriaBarco = Fachada.getInstancia().getCategoriaBarco(barco);
        hundido = false;
        golpes = 0;
    }

    public boolean isHundido() {
        return hundido;
    }

    public int getGolpes() {
        return golpes;
    }

    public CategoriaBarco getCategoriaBarco() {
        return categoriaBarco;
    }

    public void validar() throws IngresoInvalidoException {
        validarCategoriaBarco();
    }

    private void validarCategoriaBarco() throws IngresoInvalidoException {
        categoriaBarco.validar();
    }
}
