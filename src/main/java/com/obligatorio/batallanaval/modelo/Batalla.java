package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Batalla {
    private String lugar;
    private List<Ronda> rondas = new ArrayList<>();
    private EstadoBatalla estadoBatalla;
    private JugadorMaquina jugadorMaquina;
    private JugadorHumano jugadorHumano;
    private ReglaVictoria reglaVictoria;

    public Batalla(String lugar, CategoriaTactica categoriaTactica, int x, int y, List<CategoriaBarco> categoriasBarcoFlota) {
        this.lugar = Utilidad.formatearNombre(lugar);
        estadoBatalla = new EstadoBatalla("Preparación");
        jugadorMaquina = new JugadorMaquina(categoriaTactica, x, y, categoriasBarcoFlota);
        jugadorHumano = new JugadorHumano(x, y, categoriasBarcoFlota);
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

    public JugadorMaquina getJugadorMaquina() {
        return jugadorMaquina;
    }

    public JugadorHumano getJugadorHumano() {
        return jugadorHumano;
    }

    public ReglaVictoria getReglaVictoria() {
        return reglaVictoria;
    }

    public void validar() throws IngresoInvalidoException {
    validarLugar();
    validarJugadorMaquina();
    }

    private void validarJugadorMaquina() throws IngresoInvalidoException {
     if(Utilidad.contieneNulosOVacios(jugadorMaquina))
        {
            throw new IngresoInvalidoException("Jugador Invalido");
        }
    }

    private void validarLugar() throws IngresoInvalidoException {
        if(Utilidad.contieneNulosOVacios(lugar))
            {
                throw new IngresoInvalidoException("Batalla Invalida, lugar invalido");
            }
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
