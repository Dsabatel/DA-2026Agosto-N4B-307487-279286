package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public abstract class EstadoBatalla {

    private Batalla batalla;
    private NombreEstadoBatalla nombre;

    protected EstadoBatalla(Batalla batalla, NombreEstadoBatalla nombre) {
        this.batalla = batalla;
        this.nombre = nombre;
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public NombreEstadoBatalla getNombre() {
        return nombre;
    }

    public abstract void enCombate() throws IngresoInvalidoException;

    public abstract void finalizarComoGanada() throws IngresoInvalidoException;

    public abstract void finalizarComoPerdida() throws IngresoInvalidoException;
}
