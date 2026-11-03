package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class JugadorHumano extends Jugador {

    public JugadorHumano(int columnas, int filas, List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {
        super(columnas, filas, categoriasBarcoFlota);
    }

    public Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        Barco proximoBarcoParaDesplegar = getProximoBarcoParaDesplegar();
        if (proximoBarcoParaDesplegar == null) {
            throw new IngresoInvalidoException("No hay mas barcos para desplegar");
        }
        return getOceano().desplegarProximoBarco(proximoBarcoParaDesplegar, fila, columna, orientacion);
    }
}
