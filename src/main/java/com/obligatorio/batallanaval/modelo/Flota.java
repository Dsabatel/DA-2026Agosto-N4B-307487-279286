package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Flota {

    private List<Barco> barcos = new ArrayList<>();

    public Flota(List<CategoriaBarco> categoriasBarcoFlota) {
        barcos = agregarBarcos(categoriasBarcoFlota);
    }

    private List<Barco> agregarBarcos(List<CategoriaBarco> categoriasBarcoFlota) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarBarcos'");
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public void validar() throws IngresoInvalidoException {
        validarBarcos();
    }

    private void validarBarcos() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(barcos)) {
            throw new IngresoInvalidoException("Flota inválida, la lista de barcos es null o contiene nulls.");
        }
        for (Barco barco : barcos) {
            barco.validar();
        }
    }

}
