package com.obligatorio.batallanaval.modelo;

import java.util.List;

public class Flota {
    private List<Barco> barcos;

    public Flota(List<Barco> b)
    {
        barcos = b;
    }
    public Flota(Barco... b)
    {
        barcos = List.of(b);
    }
}
