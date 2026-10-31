package com.obligatorio.batallanaval.presentador.dtos;

public class BarcoCantidadesDto {

    private String nombre;
    private int cantidad;

    public BarcoCantidadesDto() {
    }

    public BarcoCantidadesDto(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

}
