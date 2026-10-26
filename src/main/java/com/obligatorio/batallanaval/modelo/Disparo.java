package com.obligatorio.batallanaval.modelo;

public class Disparo {
    private ResultadoDisparo resultado;
    private Celda celda;

    public boolean esImpacto() {
        return resultado == ResultadoDisparo.IMPACTO
                || resultado == ResultadoDisparo.BARCOHUNDIDO;
    }
}
