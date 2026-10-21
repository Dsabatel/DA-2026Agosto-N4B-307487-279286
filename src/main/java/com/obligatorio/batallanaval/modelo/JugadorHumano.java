package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class JugadorHumano extends Jugador {

    public JugadorHumano(int x, int y, List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        super(x, y, categoriasBarcoFlota);
    }

}
