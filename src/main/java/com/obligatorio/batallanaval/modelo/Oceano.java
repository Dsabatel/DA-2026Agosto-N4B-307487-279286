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

    public Oceano(int x, int y) {
        setTablero(x, y);
    }

    private void setTablero(int x, int y) {
        if (x > 0 && y > 0) {
            tablero = new Celda[y][x];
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
                if (celda.getX() != i || celda.getY() != j) {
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

    public Barco desplegarProximoBarco(Barco barco, int y, int x, Orientacion orientacion)
            throws IngresoInvalidoException {
        validarBarcoParaDesplegar(barco);
        validarOrientacion(orientacion);
        int tamanio = barco.getTamanio();
        boolean horizontal = orientacion == Orientacion.HORIZONTAL;
        validarPosicionDentroOceano(y, x, tamanio, horizontal);
        validarSinSuperposicion(y, x, tamanio, horizontal);
        validarSinAdyacencia(y, x, tamanio, horizontal);
        ocuparCeldas(barco, y, x, tamanio, horizontal);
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

    public boolean estaDentro(int y, int x) {
        return y >= 0 && y < getAltoOceano() && x >= 0 && x < getAnchoOceano();
    }

    private void validarCoordenadas(int y, int x) throws IngresoInvalidoException {
        if (!estaDentro(y, x)) {
            throw new IngresoInvalidoException(
                    "Coordenadas fuera de los límites del océano");
        }
    }

    private void validarPosicionDentroOceano(
            int y,
            int x,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        validarCoordenadas(y, x);
        if (horizontal && tamanio > tablero[0].length - x) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano, ancho insuficiente");
        }
        if (!horizontal && tamanio > tablero.length - y) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano, alto insuficiente");
        }
    }

    private void validarSinSuperposicion(
            int y,
            int x,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        for (int i = 0; i < tamanio; i++) {
            int fila = horizontal ? y : y + i;
            int columna = horizontal ? x + i : x;
            if (tablero[fila][columna].getBarco() != null) {
                throw new IngresoInvalidoException(
                        "El barco no puede superponerse con otro barco");
            }
        }
    }

    private void validarSinAdyacencia(
            int y,
            int x,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        int ultimaFila = horizontal ? y : y + tamanio - 1;
        int ultimaColumna = horizontal ? x + tamanio - 1 : x;
        int primeraFilaARevisar = Math.max(0, y - 1);
        int ultimaFilaARevisar = Math.min(tablero.length - 1, ultimaFila + 1);
        int primeraColumnaARevisar = Math.max(0, x - 1);
        int ultimaColumnaARevisar = Math.min(tablero[0].length - 1, ultimaColumna + 1);
        for (int fila = primeraFilaARevisar; fila <= ultimaFilaARevisar; fila++) {
            for (int columna = primeraColumnaARevisar; columna <= ultimaColumnaARevisar; columna++) {
                if (tablero[fila][columna].getBarco() != null) {
                    throw new IngresoInvalidoException(
                            "El barco no puede tocar otro barco, ni siquiera en diagonal");
                }
            }
        }
    }

    private void ocuparCeldas(
            Barco barco,
            int y,
            int x,
            int tamanio,
            boolean horizontal) {
        for (int i = 0; i < tamanio; i++) {
            int fila = horizontal ? y : y + i;
            int columna = horizontal ? x + i : x;
            tablero[fila][columna].ubicarBarco(barco);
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
                        barco, posicion.y, posicion.x, posicion.orientacion);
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
        for (int y = 0; y < tablero.length; y++) {
            for (int x = 0; x < tablero[0].length; x++) {
                if (tamanio <= tablero[0].length - x) {
                    posiciones.add(
                            new PosicionBarco(y, x, Orientacion.HORIZONTAL));
                }
                if (tamanio > 1 && tamanio <= tablero.length - y) {
                    posiciones.add(
                            new PosicionBarco(y, x, Orientacion.VERTICAL));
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
        private final int y;
        private final int x;
        private final Orientacion orientacion;

        private PosicionBarco(int y, int x, Orientacion orientacion) {
            this.y = y;
            this.x = x;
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

    public Celda getCelda(int y, int x) throws IngresoInvalidoException {
        validarCoordenadas(y, x);
        return tablero[y][x];
    }
}
