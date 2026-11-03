package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Flota {

    public static final int MAXIMA_CANTIDAD_BARCOS_POR_CATEGORIA = 6;
    public static final int MINIMA_CANTIDAD_BARCOS_POR_CATEGORIA = 0;
    private List<Barco> barcos = new ArrayList<>();

    public Flota(List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        setBarcos(categoriasBarcoFlota);
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    private void setBarcos(List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        if (categoriasBarcoFlota.isEmpty())
            throw new IngresoInvalidoException(
                    "Flota inválida, no se puede crear una flota sin barcos");
        for (CategoriaBarco categoriaBarco : categoriasBarcoFlota) {
            Barco barco = new Barco(categoriaBarco);
            this.barcos.add(barco);
        }
    }

    public void validar() throws IngresoInvalidoException {
        validarBarcos();
        validarCantidadBarcosXCategoria();
    }

    private void validarCantidadBarcosXCategoria() throws IngresoInvalidoException {
        List<CategoriaBarco> cb = getCategoriasDeFlota();
        for (CategoriaBarco categoria : cb) {
            int cantidad = contarBarcosDeCategoria(categoria);
            if (cantidad > MAXIMA_CANTIDAD_BARCOS_POR_CATEGORIA) {
                throw new IngresoInvalidoException("Flota inválida, no puede haber mas de "
                        + MAXIMA_CANTIDAD_BARCOS_POR_CATEGORIA + " barcos de la misma categoría");
            }
        }
    }

    public int contarBarcosDeCategoria(CategoriaBarco categoria) {
        int contador = 0;
        for (Barco barco : barcos) {
            if (barco.getCategoriaBarco().equals(categoria)) {
                contador++;
            }
        }
        return contador;
    }

    public List<CategoriaBarco> getCategoriasDeFlota() {
        List<CategoriaBarco> retorno = new ArrayList<>();
        for (Barco barco : barcos) {
            CategoriaBarco cb = barco.getCategoriaBarco();
            if (!retorno.contains(cb))
                retorno.add(cb);
        }
        return retorno;
    }

    private void validarBarcos() throws IngresoInvalidoException {
        if (barcos == null || barcos.contains(null)) {
            throw new IngresoInvalidoException("Flota inválida, la lista de barcos es null o contiene nulls.");
        }
        for (Barco barco : barcos) {
            barco.validar();
        }
    }

    public int calcularTamanioTotalFlota() {
        int retorno = 0;
        for (Barco barco : barcos) {
            retorno += barco.getTamanio();
        }
        return retorno;
    }

    public int calcularPartesSanas() {
        int sanas = 0;
        for (Barco barco : barcos) {
            sanas += barco.getPartesSanas();
        }
        return sanas;
    }

    public List<Celda> getCeldasImpactadas() {
        List<Celda> celdas = new ArrayList<>();
        for (Barco barco : barcos) {
            celdas.addAll(barco.getCeldasImpactadas());
        }
        return celdas;
    }

    public List<Celda> getCeldasSanas() {
        List<Celda> celdas = new ArrayList<>();
        for (Barco barco : barcos) {
            celdas.addAll(barco.getCeldasSanas());
        }
        return celdas;
    }

}
