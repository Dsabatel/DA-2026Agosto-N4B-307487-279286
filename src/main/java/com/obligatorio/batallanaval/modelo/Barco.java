package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Barco {

    private CategoriaBarco categoriaBarco;

    public Barco(CategoriaBarco categoriaBarco) {
        this.categoriaBarco = categoriaBarco;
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

    public String getNombreCategoria() throws IngresoInvalidoException {
        validarCategoriaBarco();
        return categoriaBarco.getNombre();
    }

    public int getTamanio() throws IngresoInvalidoException {
        validarCategoriaBarco();
        return categoriaBarco.getTamanio();
    }
}
