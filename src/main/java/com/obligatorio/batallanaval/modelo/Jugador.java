package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public abstract class Jugador {

    private final double MAXIMA_DENSIDAD_DE_OCUPACION_TOLERADA = 0.25;
    private Oceano oceano;
    private Flota flota;

    protected Jugador(int x, int y, List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        oceano = new Oceano(x, y);
        flota = new Flota(categoriasBarcoFlota);
    }

    public void validar() throws IngresoInvalidoException {
        validarOceano();
        validarFlota();
        validarDensidadOcupacion();
    }

    private void validarDensidadOcupacion() throws IngresoInvalidoException {
        if (calcularDensidadDeOcupacion() >= MAXIMA_DENSIDAD_DE_OCUPACION_TOLERADA)
            throw new IngresoInvalidoException("Jugador inválido, la flota supera la capacidad tolerada por el oceáno");
    }

    private double calcularDensidadDeOcupacion() throws IngresoInvalidoException {
        return flota.calcularTamanioTotalFlota() / (double) oceano.calcularAreaOceano();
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

    public int calcularTamanioTotalFlota() throws IngresoInvalidoException {
        return flota.calcularTamanioTotalFlota();
    }

    public int calcularPartesSanasFlota() throws IngresoInvalidoException {
        return flota.calcularTamanioTotalFlota() - oceano.calcularPartesImpactadas();
    }

    public int getAnchoOceano() throws IngresoInvalidoException {
        return oceano.getAnchoOceano();
    }

    public int getAltoOceano() throws IngresoInvalidoException {
        return oceano.getAltoOceano();
    }

    public List<Barco> getBarcosNoDesplegados() throws IngresoInvalidoException {
        validarFlota();
        List<Barco> desplegados = oceano.getBarcosDesplegados();
        List<Barco> barcosFlota = flota.getBarcos();
        List<Barco> noDesplegados = new ArrayList<>();
        for (Barco barco : barcosFlota) {
            if (!desplegados.contains(barco)) {
                noDesplegados.add(barco);
            }
        }
        return noDesplegados;
    }
}
