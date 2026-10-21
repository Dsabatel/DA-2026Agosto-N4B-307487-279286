package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Flota {

    private List<Barco> barcos;

    public Flota(List<Barco> b) {
        barcos = b;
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
