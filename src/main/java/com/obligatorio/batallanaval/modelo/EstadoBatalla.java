package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public abstract class EstadoBatalla {

    private Batalla batalla;
    private NombreEstadoBatalla nombre;

    protected EstadoBatalla(Batalla batalla, NombreEstadoBatalla nombre) {
        this.batalla = batalla;
        this.nombre = nombre;
    }

    protected Batalla getBatalla() {
        return batalla;
    }

    public NombreEstadoBatalla getNombre() {
        return nombre;
    }

    public abstract void enCombate() throws IngresoInvalidoException;

    public abstract void finalizarComoGanada() throws IngresoInvalidoException;

    public abstract void finalizarComoPerdida() throws IngresoInvalidoException;

    public abstract List<Barco> getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() throws IngresoInvalidoException;

    public abstract Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException;

    public abstract Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException;

    public abstract void librarBatalla() throws IngresoInvalidoException;

    public List<Celda> getCeldasMaquinaReveladas() {
        return new ArrayList<>();
    }

    public abstract void gestionarRonda(int fila, int columna) throws IngresoInvalidoException;
}
