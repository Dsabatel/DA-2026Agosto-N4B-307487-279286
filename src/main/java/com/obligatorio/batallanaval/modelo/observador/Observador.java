package com.obligatorio.batallanaval.modelo.observador;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public interface Observador {

    public void actualizar(Object evento, Observable origen) throws IngresoInvalidoException;

}
