package com.obligatorio.batallanaval.presentador.dtos;

import java.util.ArrayList;
import java.util.List;

public class NuevaBatallaDto {

    private String lugar;
    private int tactica;
    private Integer columnas;
    private Integer filas;
    private List<BarcoCantidadesDto> listaCantidades = new ArrayList<>();

    public NuevaBatallaDto() {
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public int getTactica() {
        return tactica;
    }

    public void setTactica(int tactica) {
        this.tactica = tactica;
    }

    public Integer getColumnas() {
        return columnas;
    }

    public void setColumnas(Integer columnas) {
        this.columnas = columnas;
    }

    public Integer getFilas() {
        return filas;
    }

    public void setFilas(Integer filas) {
        this.filas = filas;
    }

    public List<BarcoCantidadesDto> getListaCantidades() {
        return listaCantidades;
    }

    public void setListaCantidades(List<BarcoCantidadesDto> listaCantidades) {
        this.listaCantidades = listaCantidades;
    }

}
