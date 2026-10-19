package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.sistema.Fachada;

public class Barco {
    private boolean hundido;
    private int golpes;
    private CategoriaBarco categoriaBarco;

    public Barco(String barco) {
        categoriaBarco = Fachada.getInstancia().getCategoriaBarco(barco);
        hundido = false;
        golpes = 0;
    }

}
