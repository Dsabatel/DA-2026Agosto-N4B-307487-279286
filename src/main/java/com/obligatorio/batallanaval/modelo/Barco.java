package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Barco {

    private CategoriaBarco categoriaBarco;
    private List<Celda> celdas = new ArrayList<>();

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
        if (categoriaBarco == null) {
            throw new IngresoInvalidoException("Barco inválido, categoría de barco es null.");
        }
        categoriaBarco.validar();
    }

    public String getNombreCategoria() {
        return categoriaBarco.getNombre();
    }

    public int getTamanio() {
        return categoriaBarco.getTamanio();
    }

    void agregarCelda(Celda celda) {
        celdas.add(celda);
    }

    void quitarCelda(Celda celda) {
        celdas.remove(celda);
    }

    public boolean estaHundido() {
        return !celdas.isEmpty() && getPartesSanas() == 0;
    }

    public int getPartesSanas() {
        return getTamanio() - getCeldasImpactadas().size();
    }

    public List<Celda> getCeldasImpactadas() {
        List<Celda> impactadas = new ArrayList<>();
        for (Celda celda : celdas) {
            if (celda.esImpacto()) {
                impactadas.add(celda);
            }
        }
        return impactadas;
    }

    public List<Celda> getCeldasSanas() {
        List<Celda> sanas = new ArrayList<>();
        for (Celda celda : celdas) {
            if (celda.esBarcoSano()) {
                sanas.add(celda);
            }
        }
        return sanas;
    }
}
