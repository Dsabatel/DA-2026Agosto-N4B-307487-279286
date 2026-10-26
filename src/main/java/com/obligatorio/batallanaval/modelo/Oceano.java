package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Oceano {

    private final int MAXIMO_CELDAS = 12;
    private final int MINIMO_CELDAS = 6;
    private Celda[][] tablero;

    public Oceano(int x, int y) throws IngresoInvalidoException {
        setTablero(x, y);
    }

    private void setTablero(int x, int y) throws IngresoInvalidoException {
        if (x > 0 && y > 0) {
            tablero = new Celda[y][x];
            inicializarTablero();
        } else {
            tablero = null;
        }
    }

    private void inicializarTablero() throws IngresoInvalidoException {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = new Celda(i, j);
                tablero[i][j].validar();
            }
        }
    }

    public void validar() throws IngresoInvalidoException {
        validarTablero();
        validarDimensiones();
    }

    private void validarDimensiones() throws IngresoInvalidoException {
        int filas = tablero.length;
        int columnas = tablero[0].length;
        if (filas > MAXIMO_CELDAS || filas < MINIMO_CELDAS) {
            throw new IngresoInvalidoException("Océano invalido, tablero contiene una cantidad de filas inválidas");
        }
        if (columnas > MAXIMO_CELDAS || columnas < MINIMO_CELDAS) {
            throw new IngresoInvalidoException("Océano invalido, tablero contiene una cantidad de columnas inválidas");
        }
    }

    private void validarTablero() throws IngresoInvalidoException {
        if (tablero == null)
            throw new IngresoInvalidoException("Océano inválido, tablero null");
        for (int i = 0; i < tablero.length; i++) {
            if (tablero[i] == null) {
                throw new IngresoInvalidoException("Océano inválido, el tablero contiene filas null");
            }
            for (int j = 0; j < tablero[i].length; j++) {
                Celda celda = tablero[i][j];
                if (celda == null) {
                    throw new IngresoInvalidoException("Océano inválido, el tablero contiene celdas null");
                }
                celda.validar();
                if (celda.getX() != i || celda.getY() != j) {
                    throw new IngresoInvalidoException(
                            "Océano inválido, las coordenadas de una celda no coinciden con su posición en el tablero");
                }
            }
        }
    }

    public int calcularAreaOceano() throws IngresoInvalidoException {
        validar();
        return tablero.length * tablero[0].length;
    }

    public int calcularPartesImpactadas() throws IngresoInvalidoException {
        validarTablero();
        int retorno = 0;
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                if (tablero[i][j].tieneBarcoImpactado()) {
                    retorno++;
                }
            }
        }
        return retorno;
    }

    public int getAnchoOceano() throws IngresoInvalidoException {
        validar();
        return tablero[0].length;
    }

    public int getAltoOceano() throws IngresoInvalidoException {
        validar();
        return tablero.length;
    }
}
