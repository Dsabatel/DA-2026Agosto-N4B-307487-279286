package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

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

    public List<Barco> getBarcosDesplegados() throws IngresoInvalidoException {
        validarTablero();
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
        if (Utilidad.contieneNulosOVacios(barco)) {
            throw new IngresoInvalidoException("No se indicó un barco para desplegar");
        }

        barco.validar();
    }

    private void validarOrientacion(Orientacion orientacion)
            throws IngresoInvalidoException {

        if (Utilidad.contieneNulosOVacios(orientacion)) {
            throw new IngresoInvalidoException(
                    "La orientación no puede ser null");
        }
    }

    private void validarPosicionDentroOceano(
            int y,
            int x,
            int tamanio,
            boolean horizontal) throws IngresoInvalidoException {
        if (y < 0 || y >= tablero.length || x < 0 || x >= tablero[0].length) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano");
        }
        if (horizontal && tamanio > tablero[0].length - x) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano");
        }
        if (!horizontal && tamanio > tablero.length - y) {
            throw new IngresoInvalidoException(
                    "El barco no puede ubicarse fuera de los límites del océano");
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

            tablero[fila][columna].setBarco(barco);
        }
    }
}
