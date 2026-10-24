package com.obligatorio.batallanaval.modelo;

public class ReglaVictoria {

    private static ReglaVictoria instancia;

    private ReglaVictoria() {
    }

    public static synchronized ReglaVictoria getInstancia() {
        if (instancia == null) {
            instancia = new ReglaVictoria();
        }
        return instancia;
    }

    public NombreEstadoBatalla determinarEstado(int partesSanasHumanas, int partesSanasMaquina) {
        if (partesSanasHumanas == 0) {
            return NombreEstadoBatalla.GANADA;
        }

        if (partesSanasMaquina == 0) {
            return NombreEstadoBatalla.PERDIDA;
        }

        return NombreEstadoBatalla.COMBATE;
    }
}
