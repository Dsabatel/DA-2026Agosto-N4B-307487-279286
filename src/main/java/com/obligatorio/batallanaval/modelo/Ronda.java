package com.obligatorio.batallanaval.modelo;

public class Ronda {

    private Disparo disparoHumano;
    private Disparo disparoMaquina;

    public Ronda(Disparo disparoHumano, Disparo disparoMaquina) {
        this.disparoHumano = disparoHumano;
        this.disparoMaquina = disparoMaquina;
    }

    public Disparo getDisparoHumano() {
        return disparoHumano;
    }

    public Disparo getDisparoMaquina() {
        return disparoMaquina;
    }

    public Barco getBarcoHundidoPorHumano() {
        return disparoHumano.getBarcoHundido();
    }
}
