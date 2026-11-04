package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Random;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Oceano {

    public static final int MAXIMO_CELDAS = 12;
    public static final int MINIMO_CELDAS = 6;
    private Celda[][] tablero;

    public Oceano(int columnas, int filas) {
        setTablero(columnas, filas);
    }

    private void setTablero(int columnas, int filas) {
        if (columnas > 0 && filas > 0) {
            tablero = new Celda[filas][columnas];
            inicializarTablero();
        } else {
            tablero = null;
        }
    }

    private void inicializarTablero() {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = new Celda(i, j);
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
                if (celda.getFila() != i || celda.getColumna() != j) {
                    throw new IngresoInvalidoException(
                            "Océano inválido, las coordenadas de una celda no coinciden con su posición en el tablero");
                }
            }
        }
    }

    public int calcularAreaOceano() {
        return tablero.length * tablero[0].length;
    }

    public int getAnchoOceano() {
        return tablero[0].length;
    }

    public int getAltoOceano() {
        return tablero.length;
    }

    public List<Barco> getBarcosDesplegados() {
        List<Barco> barcosDesplegados = new ArrayList<>();
        for (Celda[] fila : tablero) {
            for (Celda celda : fila) {
                Barco barco = celda.getBarco();
                if (barco != null && !barcosDesplegados.contains(barco)) {
                    barcosDesplegados.add(barco);
                }
            }
        }
        return barcosDesplegados;
    }

    public Barco desplegarProximoBarco(Barco barco, int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        validarBarcoParaDesplegar(barco);
        validarOrientacion(orientacion);
        int tamanio = barco.getTamanio();
        boolean horizontal = orientacion == Orientacion.HORIZONTAL;
        validarPosicionDentroOceano(fila, columna, tamanio, horizontal);
        validarSinSuperposicion(fila, columna, tamanio, horizontal);
        validarSinAdyacencia(fila, columna, tamanio, horizontal);
        ocuparCeldas(barco, fila, columna, tamanio, horizontal);
        return barco;
    }

    private void validarBarcoParaDesplegar(Barco barco) throws IngresoInvalidoException {
        if (barco == null) {
            throw new IngresoInvalidoException("No se indicó un barco para desplegar");
        }

        barco.validar();
    }

    private void validarOrientacion(Orientacion orientacion)
            throws IngresoInvalidoException {

        if (orientacion == null) {
            throw new IngresoInvalidoException(
                    "La orientación no puede ser null");
        }
    }

    public boolean estaDentro(int fila, int columna) {
        return fila >= 0 && fila < getAltoOceano() && columna >= 0 && columna < getAnchoOceano();
    }

    private void validarCoordenadas(int fila, int columna) throws IngresoInvalidoException {
        if (!estaDentro(fila, columna)) {
            throw new IngresoInvalidoException(
                    "Coordenadas fuera de los límites del océano");
        }
    }

    private void validarPosicionDentroOceano(
            int fila,
            int columna,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        validarCoordenadas(fila, columna);
        if (horizontal && tamanio > tablero[0].length - columna) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano, ancho insuficiente");
        }
        if (!horizontal && tamanio > tablero.length - fila) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano, alto insuficiente");
        }
    }

    private void validarSinSuperposicion(
            int fila,
            int columna,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        for (int i = 0; i < tamanio; i++) {
            int celdaFila = horizontal ? fila : fila + i;
            int celdaColumna = horizontal ? columna + i : columna;
            if (tablero[celdaFila][celdaColumna].getBarco() != null) {
                throw new IngresoInvalidoException(
                        "El barco no puede superponerse con otro barco");
            }
        }
    }

    private void validarSinAdyacencia(
            int fila,
            int columna,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        int ultimaFila = horizontal ? fila : fila + tamanio - 1;
        int ultimaColumna = horizontal ? columna + tamanio - 1 : columna;
        int primeraFilaARevisar = Math.max(0, fila - 1);
        int ultimaFilaARevisar = Math.min(tablero.length - 1, ultimaFila + 1);
        int primeraColumnaARevisar = Math.max(0, columna - 1);
        int ultimaColumnaARevisar = Math.min(tablero[0].length - 1, ultimaColumna + 1);
        for (int filaRevisada = primeraFilaARevisar; filaRevisada <= ultimaFilaARevisar; filaRevisada++) {
            for (int columnaRevisada = primeraColumnaARevisar; columnaRevisada <= ultimaColumnaARevisar;
                    columnaRevisada++) {
                if (tablero[filaRevisada][columnaRevisada].getBarco() != null) {
                    throw new IngresoInvalidoException(
                            "El barco no puede tocar otro barco, ni siquiera en diagonal");
                }
            }
        }
    }

    private void ocuparCeldas(
            Barco barco,
            int fila,
            int columna,
            int tamanio,
            boolean horizontal) {
        for (int i = 0; i < tamanio; i++) {
            int celdaFila = horizontal ? fila : fila + i;
            int celdaColumna = horizontal ? columna + i : columna;
            tablero[celdaFila][celdaColumna].ubicarBarco(barco);
        }
    }

    public List<Celda> getCeldasConBarcos() {
        List<Celda> celdas = new ArrayList<>();
        for (Celda[] fila : tablero) {
            for (Celda celda : fila) {
                if (celda.getBarco() != null) {
                    celdas.add(celda);
                }
            }
        }
        return celdas;
    }

    public void desplegarFlotaAleatoriamente(List<Barco> barcos)
            throws IngresoInvalidoException {
        if (barcos == null || barcos.contains(null)) {
            throw new IngresoInvalidoException(
                    "No se puede desplegar la flota con datos inválidos");
        }
        if (!desplegarBarcosRecursivamente(barcos, 0)) {
            throw new IngresoInvalidoException(
                    "No existe una distribución válida para la flota en este océano");
        }
    }

    private boolean desplegarBarcosRecursivamente(
            List<Barco> barcos,
            int indice) {
        if (indice == barcos.size()) {
            return true;
        }
        Barco barco = barcos.get(indice);
        List<PosicionBarco> posiciones = generarPosiciones(barco);
        Collections.shuffle(posiciones, new Random());
        for (PosicionBarco posicion : posiciones) {
            try {
                desplegarProximoBarco(
                        barco, posicion.fila, posicion.columna, posicion.orientacion);
            } catch (IngresoInvalidoException posicionInvalida) {
                continue;
            }
            if (desplegarBarcosRecursivamente(barcos, indice + 1)) {
                return true;
            }
            retirarBarco(barco);
        }
        return false;
    }

    private List<PosicionBarco> generarPosiciones(Barco barco) {
        List<PosicionBarco> posiciones = new ArrayList<>();
        int tamanio = barco.getTamanio();
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int columna = 0; columna < tablero[0].length; columna++) {
                if (tamanio <= tablero[0].length - columna) {
                    posiciones.add(
                            new PosicionBarco(fila, columna, Orientacion.HORIZONTAL));
                }
                if (tamanio > 1 && tamanio <= tablero.length - fila) {
                    posiciones.add(
                            new PosicionBarco(fila, columna, Orientacion.VERTICAL));
                }
            }
        }
        return posiciones;
    }

    private void retirarBarco(Barco barco) {
        for (Celda[] fila : tablero) {
            for (Celda celda : fila) {
                if (celda.getBarco() == barco) {
                    celda.quitarBarco();
                }
            }
        }
    }

    private static class PosicionBarco {
        private final int fila;
        private final int columna;
        private final Orientacion orientacion;

        private PosicionBarco(int fila, int columna, Orientacion orientacion) {
            this.fila = fila;
            this.columna = columna;
            this.orientacion = orientacion;
        }
    }

    public List<Celda> getCeldasConAgua() {
        List<Celda> celdas = new ArrayList<>();
        for (Celda[] fila : tablero) {
            for (Celda celda : fila) {
                if (celda.esAgua()) {
                    celdas.add(celda);
                }
            }
        }
        return celdas;
    }

    public List<Celda> getCeldasSinDisparar() {
        List<Celda> celdas = new ArrayList<>();
        for (Celda[] fila : tablero) {
            for (Celda celda : fila) {
                if (!celda.fueDisparada()) {
                    celdas.add(celda);
                }
            }
        }
        return celdas;
    }

    public Celda getCelda(int fila, int columna) throws IngresoInvalidoException {
        validarCoordenadas(fila, columna);
        return tablero[fila][columna];
    }
}
