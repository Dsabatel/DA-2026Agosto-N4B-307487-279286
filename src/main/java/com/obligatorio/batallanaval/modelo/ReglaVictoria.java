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

}
