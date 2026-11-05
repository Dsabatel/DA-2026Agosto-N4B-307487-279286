package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public interface EstrategiaDespliegue {

    void desplegar(Jugador jugador) throws IngresoInvalidoException;

}
