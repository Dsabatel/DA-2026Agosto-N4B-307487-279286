package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Flota {

    private List<Barco> barcos;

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
