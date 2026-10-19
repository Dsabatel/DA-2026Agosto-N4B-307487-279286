package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Flota {

    private List<Barco> barcos;

    public Flota(List<Barco> b) {
        barcos = b;
    }

    public Flota(Barco... b) {
        barcos = List.of(b);
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public void validar() throws IngresoInvalidoException {
        validarBarcos();
    }

    private void validarBarcos() throws IngresoInvalidoException {
        for (Barco barco : barcos) {
            barco.validar();
        }
    }

}
