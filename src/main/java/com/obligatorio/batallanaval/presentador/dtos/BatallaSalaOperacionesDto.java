package com.obligatorio.batallanaval.presentador.dtos;

import com.obligatorio.batallanaval.modelo.Batalla;

public class BatallaSalaOperacionesDto {

    private String lugarDelCombate;
    private int anchoOceano;
    private int altoOceano;
    private String etiquetaEstado;
    private String claseEstado;
    private int posicion;
    private int tamanioTotalFlota;
    private int partesSanasMaquina;
    private int partesSanasHumano;

    public BatallaSalaOperacionesDto(Batalla batalla, String etiquetaEstado, String claseEstado, int posicion) {
        this.etiquetaEstado = etiquetaEstado;
        this.claseEstado = claseEstado;
        this.posicion = posicion;
        this.lugarDelCombate = batalla.getLugar();
        this.anchoOceano = batalla.getAnchoOceano();
        this.altoOceano = batalla.getAltoOceano();
        this.tamanioTotalFlota = batalla.calcularTamanioTotalFlota();
        this.partesSanasMaquina = batalla.calcularPartesSanasFlotaMaquina();
        this.partesSanasHumano = batalla.calcularPartesSanasFlotaHumana();
    }

    public String getLugarDelCombate() {
        return lugarDelCombate;
    }

    public int getAnchoOceano() {
        return anchoOceano;
    }

    public int getAltoOceano() {
        return altoOceano;
    }

    public String getEtiquetaEstado() {
        return etiquetaEstado;
    }

    public String getClaseEstado() {
        return claseEstado;
    }

    public int getPosicion() {
        return posicion;
    }

    public int getTamanioTotalFlota() {
        return tamanioTotalFlota;
    }

    public int getPartesSanasMaquina() {
        return partesSanasMaquina;
    }

    public int getPartesSanasHumano() {
        return partesSanasHumano;
    }

}
