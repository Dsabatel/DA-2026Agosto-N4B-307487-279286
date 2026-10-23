package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Barco {
    private boolean hundido;
    private int golpes;
    private CategoriaBarco categoriaBarco;

    public Barco(CategoriaBarco categoriaBarco) {
        this.categoriaBarco = categoriaBarco;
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
        if (Utilidad.contieneNulosOVacios(categoriaBarco)) {
            throw new IngresoInvalidoException("Barco inválido, categoría de barco es null.");
        }
        categoriaBarco.validar();
    }

    public int getTamanio() throws IngresoInvalidoException {
        validarCategoriaBarco();
        return categoriaBarco.getTamanio();
    }
}
