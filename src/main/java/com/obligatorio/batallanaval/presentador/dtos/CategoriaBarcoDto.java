package com.obligatorio.batallanaval.presentador.dtos;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;

public class CategoriaBarcoDto {

    private String nombre;
    private int tamanio;

    public CategoriaBarcoDto(CategoriaBarco categoriaBarco) {
        this.nombre = categoriaBarco.getNombre();
        this.tamanio = categoriaBarco.getTamanio();
    }

    public CategoriaBarcoDto(Barco barco) {
        this.nombre = barco.getNombreCategoria();
        this.tamanio = barco.getTamanio();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    public static List<CategoriaBarcoDto> categoriaBarcoAlistaDtos(List<CategoriaBarco> categoriasBarco) {
        List<CategoriaBarcoDto> dtos = new ArrayList<>();
        for (CategoriaBarco cb : categoriasBarco) {
            dtos.add(new CategoriaBarcoDto(cb));
        }
        return dtos;
    }

    public static List<CategoriaBarcoDto> barcoAlistaDtos(List<Barco> barcos) {
        List<CategoriaBarcoDto> dtos = new ArrayList<>();
        for (Barco barco : barcos) {
            dtos.add(new CategoriaBarcoDto(barco));
        }
        return dtos;
    }
}
