package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class DespliegueFijo implements EstrategiaDespliegue {
    private final List<UbicacionBarco> ubicaciones;

    public DespliegueFijo(List<UbicacionBarco> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    @Override
    public void desplegar(Jugador jugador) throws IngresoInvalidoException {
        for (UbicacionBarco ubicacion : ubicaciones) {
            jugador.ubicarProximoBarco(ubicacion.getFila(), ubicacion.getColumna(), ubicacion.getOrientacion());
        }
    }
}
