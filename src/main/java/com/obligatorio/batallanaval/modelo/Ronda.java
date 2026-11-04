package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Ronda {

    private Disparo disparoHumano;
    private Disparo disparoMaquina;

    public Ronda(Celda celdaMaquina) throws IngresoInvalidoException {
        setDisparoHumano(celdaMaquina);
    }

    private void setDisparoHumano(Celda celdaMaquina) throws IngresoInvalidoException {
        Disparo disparo = new Disparo(celdaMaquina);
        disparo.validar();
        celdaMaquina.registrarDisparo(disparo);
        disparoHumano = disparo;
    }

    public void setDisparoMaquina(Celda celdaHumano) throws IngresoInvalidoException {
        Disparo disparo = new Disparo(celdaHumano);
        disparo.validar();
        celdaHumano.registrarDisparo(disparo);
        disparoMaquina = disparo;
    }

    public Celda getPosicionDisparadaPorMaquina() {
        return disparoMaquina == null ? null : disparoMaquina.getCelda();
    }

    public Barco getBarcoHundidoPorHumano() {
        return disparoHumano.getBarcoHundido();
    }

    public void validar() throws IngresoInvalidoException {
        validarDisparoHumano();
    }

    private void validarDisparoHumano() throws IngresoInvalidoException {
        if (disparoHumano == null) {
            throw new IngresoInvalidoException("Ronda inválida, disparo humano es null");
        }
    }
}
