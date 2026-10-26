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

    public Batalla(String lugar, CategoriaTactica categoriaTactica, int x, int y,
            List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        this.lugar = Utilidad.formatearNombre(lugar);
        estadoBatalla = new EstadoEnPreparacion(this);
        setJugadorMaquina(categoriaTactica, x, y, categoriasBarcoFlota);
        setJugadorHumano(x, y, categoriasBarcoFlota);
        reglaVictoria = ReglaVictoria.getInstancia();
    }

    public String getLugar() {
        return lugar;
    }

    public int getAnchoOceano() throws IngresoInvalidoException {
        return jugadorMaquina.getAnchoOceano();
    }

    public int getAltoOceano() throws IngresoInvalidoException {
        return jugadorMaquina.getAltoOceano();
    }

    private void setJugadorMaquina(CategoriaTactica categoriaTactica, int x, int y,
            List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        JugadorMaquina jm = new JugadorMaquina(categoriaTactica, x, y, categoriasBarcoFlota);
        jm.validar();
        this.jugadorMaquina = jm;
    }

    private void setJugadorHumano(int x, int y, List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {
        JugadorHumano jh = new JugadorHumano(x, y, categoriasBarcoFlota);
        jh.validar();
        this.jugadorHumano = jh;
    }

    public void validar() throws IngresoInvalidoException {
        validarLugar();
        validarJugadorMaquina();
        validarJugadorHumano();
    }

    private void validarJugadorHumano() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(jugadorMaquina)) {
            throw new IngresoInvalidoException("Batalla inválida, jugador humano null");
        }
        jugadorHumano.validar();
    }

    private void validarJugadorMaquina() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(jugadorMaquina)) {
            throw new IngresoInvalidoException("Batalla inválida, jugador máquina null");
        }
        jugadorMaquina.validar();
    }

    private void validarLugar() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(lugar)) {
            throw new IngresoInvalidoException("Batalla inválida, lugar es null, vacío o espacio en blanco");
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

    public int calcularPartesSanasFlotaHumana() throws IngresoInvalidoException {
        return jugadorHumano.calcularPartesSanasFlota();
    }

    public int calcularPartesSanasFlotaMaquina() throws IngresoInvalidoException {
        return jugadorMaquina.calcularPartesSanasFlota();
    }

    public int calcularTamanioTotalFlota() throws IngresoInvalidoException {
        return jugadorMaquina.calcularTamanioTotalFlota();
    }

    // ******************* Métodos relacionados con el estado *********************

    public NombreEstadoBatalla getEstadoBatalla() {
        return estadoBatalla.getNombre();
    }

    protected void cambiarEstado(EstadoBatalla estadoBatalla) {
        this.estadoBatalla = estadoBatalla;
    }

    public void enCombate() throws IngresoInvalidoException {
        estadoBatalla.enCombate();
    }

    public void finalizarComoGanada() throws IngresoInvalidoException {
        estadoBatalla.finalizarComoGanada();
    }

    public void finalizarComoPerdida() throws IngresoInvalidoException {
        estadoBatalla.finalizarComoPerdida();
    }

}
