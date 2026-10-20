package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Batalla {
    private String lugar;
    private List<Ronda> rondas = new ArrayList<>();
    private EstadoBatalla estadoBatalla;
    private Map<String, Flota> flotasParaDesplegar;
    private JugadorMaquina jugadorMaquina;
    private JugadorHumano jugadorHumano;
    private ReglaVictoria reglaVictoria;

    public Batalla(String lugar, CategoriaTactica categoriaTactica, int x, int y, List<Barco> barcosParaFlota) {
        this.lugar = Utilidad.formatearNombre(lugar);
        estadoBatalla = new EstadoBatalla("Preparación");
        agregarFlotasParaDesplegar(barcosParaFlota);
        jugadorMaquina = new JugadorMaquina(categoriaTactica, x, y, barcosParaFlota);
        jugadorHumano = new JugadorHumano(x, y, barcosParaFlota);
        reglaVictoria = ReglaVictoria.getInstancia();
    }

    public String getLugar() {
        return lugar;
    }

    public List<Ronda> getRondas() {
        return rondas;
    }

    public EstadoBatalla getEstadoBatalla() {
        return estadoBatalla;
    }

    public Map<String, Flota> getFlotas() {
        return flotasParaDesplegar;
    }

    public JugadorMaquina getJugadorMaquina() {
        return jugadorMaquina;
    }

    public JugadorHumano getJugadorHumano() {
        return jugadorHumano;
    }

    public ReglaVictoria getReglaVictoria() {
        return reglaVictoria;
    }

    private void agregarFlotasParaDesplegar(List<Barco> barcosParaFlota) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearFlotasParaBatalla'");
    }

    public void validar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'validar'");
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((lugar == null) ? 0 : lugar.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Batalla other = (Batalla) obj;
        if (lugar == null) {
            if (other.lugar != null)
                return false;
        } else if (!lugar.equals(other.lugar))
            return false;
        return true;
    }

}
