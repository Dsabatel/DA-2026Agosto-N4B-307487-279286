package com.obligatorio.batallanaval.modelo;

public class Disparo {

    private Celda celda;

    private Barco barcoHundido;// TODO boolean

    void setBarcoHundido(Barco barco) {
        this.barcoHundido = barco;
    }

    public boolean hundioBarco() {
        return barcoHundido != null;
    }

    public Barco getBarcoHundido() {
        return barcoHundido;
    }

}
