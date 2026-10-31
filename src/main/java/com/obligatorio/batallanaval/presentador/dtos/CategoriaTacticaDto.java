package com.obligatorio.batallanaval.presentador.dtos;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.CategoriaTactica;

public class CategoriaTacticaDto {

    private String nombre;

    public CategoriaTacticaDto(CategoriaTactica categoriaTactica) {
        this.nombre = categoriaTactica.getNombre();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static List<CategoriaTacticaDto> listaDtos(List<CategoriaTactica> categoriasTactica) {
        List<CategoriaTacticaDto> dtos = new ArrayList<>();
        for (CategoriaTactica ct : categoriasTactica) {
            dtos.add(new CategoriaTacticaDto(ct));
        }
        return dtos;
    }
}
