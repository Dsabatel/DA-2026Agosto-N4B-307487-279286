package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Flota {

    private static final int CANTIDAD_BARCOS_POR_CATEGORIA = 6;
    private List<Barco> barcos = new ArrayList<>();

    public Flota(List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        setBarcos(categoriasBarcoFlota);
    }

    // CU02 parte 1 (paso 2): máximo de barcos por tipo para mostrar en el formulario.
    // Es static porque es una regla de todas las flotas, no de una en particular.
    public static int getCantidadBarcosPorCategoria() {
        return CANTIDAD_BARCOS_POR_CATEGORIA;
    }
    
    // CU02 parte 1 (flujo alternativo del paso 3): si todas las cantidades son 0 la lista
    // llega vacía y se lanza error. Crea un Barco por cada categoría recibida.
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

    public void validar() throws IngresoInvalidoException {
        validarBarcos();
        validarCantidadBarcosXCategoria();
    }

    // CU02 parte 1 (flujo alternativo del paso 3): no más de 6 barcos de un mismo tipo.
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

    // CU02 parte 1: suma de los tamaños de todos los barcos, se usa para la densidad de ocupación.
    public int calcularTamanioTotalFlota() throws IngresoInvalidoException {
        validarBarcos();
        int retorno = 0;
        for (Barco barco : barcos) {
            retorno += barco.getTamanio();
        }
        return retorno;
    }

}
