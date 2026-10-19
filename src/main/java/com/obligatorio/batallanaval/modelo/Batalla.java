package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class Batalla {
    private String lugar;
    private List<Ronda> rondas = new ArrayList<>();
    private EstadoBatalla estadoBatalla;
    private List<Flota> flotas;
    private JugadorMaquina jugadorMaquina;
    private JugadorHumano jugadorHumano;
    private ReglaVictoria reglaVictoria;

    public Batalla(String lugar, CategoriaTactica categoriaTactica, int x, int y, List<Barco> barcosParaFlota) {
        this.lugar = lugar;
        estadoBatalla = new EstadoBatalla("Preparación");
        agregarFlotasParaBatalla(barcosParaFlota);
        jugadorMaquina = new JugadorMaquina(categoriaTactica, x, y, barcosParaFlota);
        jugadorHumano = new JugadorHumano(x, y, barcosParaFlota);
        reglaVictoria = ReglaVictoria.getInstancia();
    }

    private void agregarFlotasParaBatalla(List<Barco> barcosParaFlota) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearFlotasParaBatalla'");
    }

    public void validar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'validar'");
    }

}
