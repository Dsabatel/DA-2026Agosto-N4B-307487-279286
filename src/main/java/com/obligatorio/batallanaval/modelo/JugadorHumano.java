package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class JugadorHumano extends Jugador {

    public JugadorHumano(int x, int y, List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        super(x, y, categoriasBarcoFlota);
    }

    public Barco ubicarProximoBarcoHumano(int y, int x, Orientacion orientacion) throws IngresoInvalidoException {
        Barco proximoBarcoParaDesplegar = getProximoBarcoParaDesplegar();
        if (Utilidad.contieneNulosOVacios(proximoBarcoParaDesplegar)) {
            throw new IngresoInvalidoException("No hay mas barcos para desplegar");
        }
        return getOceano().desplegarProximoBarco(proximoBarcoParaDesplegar, y, x, orientacion);
    }
}
