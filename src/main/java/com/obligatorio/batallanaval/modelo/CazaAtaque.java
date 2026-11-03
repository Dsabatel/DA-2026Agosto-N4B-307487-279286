package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class CazaAtaque extends Tactica {

    private static final int[] DF = { 1, -1, 0, 0 };
    private static final int[] DC = { 0, 0, 1, -1 };

    private final Random random = new Random();
    private final List<Celda> impactosPendientes = new ArrayList<>();

    @Override
    public Celda obtenerPosicionProximoDisparo(Oceano oceanoObjetivo, Celda ultimaPosicion)
            throws IngresoInvalidoException {
        registrarResultado(ultimaPosicion);
        if (impactosPendientes.isEmpty()) {
            return disparoAleatorio(oceanoObjetivo);
        }
        if (impactosPendientes.size() >= 2 && hayDosImpactosAlineados()) {
            return disparoEnLinea(oceanoObjetivo);
        }
        return disparoAdyacente(oceanoObjetivo);
    }

    private void registrarResultado(Celda ultimaPosicion) {
        if (ultimaPosicion == null || !ultimaPosicion.esImpacto()) {
            return;
        }
        if (ultimaPosicion.getBarco().estaHundido()) {
            impactosPendientes.clear();
        } else {
            impactosPendientes.add(ultimaPosicion);
        }
    }

    private Celda disparoAleatorio(Oceano oceano) {
        List<Celda> sinDisparar = oceano.getCeldasSinDisparar();
        return sinDisparar.get(random.nextInt(sinDisparar.size()));
    }

    private Celda disparoAdyacente(Oceano oceano) throws IngresoInvalidoException {
        for (Celda impacto : impactosPendientes) {
            for (int direccion = 0; direccion < DF.length; direccion++) {
                Celda candidata = celdaSinDispararEn(oceano, impacto, DF[direccion], DC[direccion]);
                if (candidata != null) {
                    return candidata;
                }
            }
        }
        return disparoAleatorio(oceano);
    }

    private boolean hayDosImpactosAlineados() {
        Celda primero = impactosPendientes.get(0);
        Celda segundo = impactosPendientes.get(1);
        return primero.getFila() == segundo.getFila() || primero.getColumna() == segundo.getColumna();
    }

    private Celda disparoEnLinea(Oceano oceano) throws IngresoInvalidoException {
        Celda primero = impactosPendientes.get(0);
        Celda segundo = impactosPendientes.get(1);
        int df = Integer.signum(segundo.getFila() - primero.getFila());
        int dc = Integer.signum(segundo.getColumna() - primero.getColumna());
        for (Celda impacto : impactosPendientes) {
            Celda adelante = celdaSinDispararEn(oceano, impacto, df, dc);
            if (adelante != null) {
                return adelante;
            }
            Celda atras = celdaSinDispararEn(oceano, impacto, -df, -dc);
            if (atras != null) {
                return atras;
            }
        }
        return disparoAleatorio(oceano);
    }

    private Celda celdaSinDispararEn(Oceano oceano, Celda origen, int df, int dc)
            throws IngresoInvalidoException {
        int fila = origen.getFila() + df;
        int columna = origen.getColumna() + dc;
        if (!oceano.estaDentro(fila, columna)) {
            return null;
        }
        Celda celda = oceano.getCelda(fila, columna);
        return celda.fueDisparada() ? null : celda;
    }

}
