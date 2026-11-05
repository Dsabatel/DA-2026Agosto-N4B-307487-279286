package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class JugadorHumano extends Jugador {

    public JugadorHumano(int columnas, int filas, List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {
        super(columnas, filas, categoriasBarcoFlota);
    }
}
