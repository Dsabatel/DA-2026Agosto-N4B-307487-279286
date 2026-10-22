package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Flota {

    private final int CANTIDAD_BARCOS_POR_CATEGORIA = 6;
    private List<Barco> barcos = new ArrayList<>();

    public Flota(List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        setBarcos(categoriasBarcoFlota);
    }

    private void setBarcos(List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        if (categoriasBarcoFlota.isEmpty())
            throw new IngresoInvalidoException(
                    "Flota inválida, no se puede crear una flota sin barcos");
        for (CategoriaBarco categoriaBarco : categoriasBarcoFlota) {
            Barco barco = new Barco(categoriaBarco);
            barco.validar();
            this.barcos.add(barco);
        }
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public void validar() throws IngresoInvalidoException {
        validarBarcos();
        validarCantidadBarcosXCategoria();
    }

    // TODO Se podría mejorar la eficiencia, actualmente es O(N²)
    private void validarCantidadBarcosXCategoria() throws IngresoInvalidoException {
        List<CategoriaBarco> cb = getCategoriasDeFlota();
        for (CategoriaBarco categoria : cb) {
            int cantidad = contarBarcosDeCategoria(categoria);
            if (cantidad > CANTIDAD_BARCOS_POR_CATEGORIA) {
                throw new IngresoInvalidoException("Flota inválida, no puede haber mas de "
                        + CANTIDAD_BARCOS_POR_CATEGORIA + " barcos de la misma categoría");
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
        if (!Utilidad.contieneNulosOVacios(barcos)) {
            for (Barco barco : barcos) {
                CategoriaBarco cb = barco.getCategoriaBarco();
                if (!retorno.contains(cb))
                    retorno.add(cb);
            }
        }
        return retorno;
    }

    private void validarBarcos() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(barcos)) {
            throw new IngresoInvalidoException("Flota inválida, la lista de barcos es null o contiene nulls.");
        }
        for (Barco barco : barcos) {
            barco.validar();
        }
    }

    public int calcularTamanioTotalFlota() throws IngresoInvalidoException {
        validarBarcos();
        int retorno = 0;
        for (Barco barco : barcos) {
            retorno += barco.getTamanio();
        }
        return retorno;
    }

}
