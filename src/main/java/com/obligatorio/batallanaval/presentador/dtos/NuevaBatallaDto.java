package com.obligatorio.batallanaval.presentador.dtos;

import java.util.ArrayList;
import java.util.List;

public class NuevaBatallaDto {

    private String lugar;
    private int tactica;
    private Integer x;
    private Integer y;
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

    public Integer getX() {
        return x;
    }

    public void setX(Integer x) {
        this.x = x;
    }

    public Integer getY() {
        return y;
    }

    public void setY(Integer y) {
        this.y = y;
    }

    public List<BarcoCantidadesDto> getListaCantidades() {
        return listaCantidades;
    }

    public void setListaCantidades(List<BarcoCantidadesDto> listaCantidades) {
        this.listaCantidades = listaCantidades;
    }

}
