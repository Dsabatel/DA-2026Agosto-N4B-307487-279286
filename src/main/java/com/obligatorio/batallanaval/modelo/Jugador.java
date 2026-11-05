package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public abstract class Jugador {

    private static final double MAXIMA_DENSIDAD_DE_OCUPACION_TOLERADA = 0.25;
    private static final int INDEX_BARCO_MAYOR_TAMANIO_DE_LISTA_ORDENADA_DESC = 0;
    private Oceano oceano;
    private Flota flota;

    protected Jugador(int columnas, int filas, List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {
        oceano = new Oceano(columnas, filas);
        flota = new Flota(categoriasBarcoFlota);
    }

    protected Oceano getOceano() {
        return oceano;
    };

    public void validar() throws IngresoInvalidoException {
        validarOceano();
        validarFlota();
        validarDensidadOcupacion();
    }

    private void validarDensidadOcupacion() throws IngresoInvalidoException {
        if (calcularDensidadDeOcupacion() >= MAXIMA_DENSIDAD_DE_OCUPACION_TOLERADA)
            throw new IngresoInvalidoException("Jugador inválido, la flota supera la capacidad tolerada por el oceáno");
    }

    private double calcularDensidadDeOcupacion() {
        return flota.calcularTamanioTotalFlota() / (double) oceano.calcularAreaOceano();
    }

    private void validarFlota() throws IngresoInvalidoException {
        if (flota == null)
            throw new IngresoInvalidoException("Jugador inválido, flota es null");
        flota.validar();
    }

    private void validarOceano() throws IngresoInvalidoException {
        if (oceano == null)
            throw new IngresoInvalidoException("Jugador inválido, oceano es null");
        oceano.validar();
    }

    public int calcularTamanioTotalFlota() {
        return flota.calcularTamanioTotalFlota();
    }

    public int getAnchoOceano() {
        return oceano.getAnchoOceano();
    }

    public int getAltoOceano() {
        return oceano.getAltoOceano();
    }

    public List<Barco> getBarcosNoDesplegados() {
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

    public List<Barco> getBarcosNoDesplegadosOrdenadosPorTamanioDesc() {
        List<Barco> noDesplegados = getBarcosNoDesplegados();
        noDesplegados.sort(
                Comparator.comparingInt(
                        (Barco barco) -> barco.getCategoriaBarco().getTamanio()).reversed());
        return noDesplegados;
    }

    public Barco getProximoBarcoParaDesplegar() {
        List<Barco> barcos = getBarcosNoDesplegadosOrdenadosPorTamanioDesc();
        if (barcos.isEmpty()) {
            return null;
        }
        return barcos.get(INDEX_BARCO_MAYOR_TAMANIO_DE_LISTA_ORDENADA_DESC);
    }

    public Barco ubicarProximoBarco(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        Barco proximoBarco = getProximoBarcoParaDesplegar();
        if (proximoBarco == null) {
            throw new IngresoInvalidoException("No hay mas barcos para desplegar");
        }
        return getOceano().desplegarProximoBarco(proximoBarco, fila, columna, orientacion);
    }

    public List<Celda> getCeldasDeOceanoConBarco() {
        return oceano.getCeldasConBarcos();
    }

    public boolean quedanBarcosPorDesplegar() {
        return getProximoBarcoParaDesplegar() != null;
    }

    public int calcularPartesSanasFlota() {
        return flota.calcularPartesSanas();
    }

    public List<Celda> getCeldasDeOceanoConImpacto() {
        return flota.getCeldasImpactadas();
    }

    public List<Celda> getCeldasDeOceanoConBarcoSano() {
        return flota.getCeldasSanas();
    }

    public List<Celda> getCeldasDeOceanoConAgua() {
        return oceano.getCeldasConAgua();
    }

    public Celda getCeldaDeOceano(int fila, int columna) throws IngresoInvalidoException {
        return oceano.getCelda(fila, columna);
    }
}
