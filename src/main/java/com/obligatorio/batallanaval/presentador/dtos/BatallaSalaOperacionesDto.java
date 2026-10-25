package com.obligatorio.batallanaval.presentador.dtos;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class BatallaSalaOperacionesDto {

    private String lugarDelCombate;
    private int anchoOceano;
    private int altoOceano;
    private String estado;
    private int tamanioTotalFlota;
    private int partesSanasMaquina;
    private int partesSanasHumano;

    public BatallaSalaOperacionesDto(Batalla batalla) throws IngresoInvalidoException {
        this.lugarDelCombate = batalla.getLugar();
        this.anchoOceano = batalla.getAnchoOceano();
        this.altoOceano = batalla.getAltoOceano();
        this.estado = batalla.getEstadoBatalla().toString();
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

    public String getEstado() {
        return estado;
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

    public static List<BatallaSalaOperacionesDto> listaDtos(List<Batalla> batallas) throws IngresoInvalidoException {
        List<BatallaSalaOperacionesDto> dtos = new ArrayList<>();
        for (Batalla batalla : batallas) {
            dtos.add(new BatallaSalaOperacionesDto(batalla));
        }
        return dtos;
    }

}
