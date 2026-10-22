package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public abstract class Jugador {

    private Oceano oceano;
    private Flota flota;

    protected Jugador(int x, int y, List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        setOceano(x, y);
        setFlota(categoriasBarcoFlota);
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Flota getFlota() {
        return flota;
    }

    private void setOceano(int x, int y) throws IngresoInvalidoException {
        Oceano o = new Oceano(x, y);
        o.validar();
        this.oceano = o;
    }

    private void setFlota(List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        Flota f = new Flota(categoriasBarcoFlota);
        f.validar();
        this.flota = f;
    }

    public void validar() throws IngresoInvalidoException {
        validarOceano();
        validarFlota();
    }

    private void validarFlota() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(flota))
            throw new IngresoInvalidoException("Jugador inválido, flota es null");
        flota.validar();
    }

    private void validarOceano() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(oceano))
            throw new IngresoInvalidoException("Jugador inválido, oceano es null");
        oceano.validar();
    }
}
