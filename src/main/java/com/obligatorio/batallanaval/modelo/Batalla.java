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
        jugadorMaquina = new JugadorMaquina(categoriaTactica, x, y, categoriasBarcoFlota);
        jugadorHumano = new JugadorHumano(x, y, categoriasBarcoFlota);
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

    public void validar() throws IngresoInvalidoException {
        validarLugar();
        validarJugadorMaquina();
        validarJugadorHumano();
    }

    private void validarJugadorHumano() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(jugadorHumano)) {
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
        return jugadorHumano.calcularTamanioTotalFlota() - contarImpactos(true);
    }

    public int calcularPartesSanasFlotaMaquina() throws IngresoInvalidoException {
        return jugadorMaquina.calcularTamanioTotalFlota() - contarImpactos(false);
    }

    public int calcularTamanioTotalFlota() throws IngresoInvalidoException {
        return jugadorMaquina.calcularTamanioTotalFlota();
    }

    private int contarImpactos(boolean disparosHumanos) {
        int impactos = 0;
        for (Ronda ronda : rondas) {
            Disparo disparo = disparosHumanos
                    ? ronda.getDisparoHumano()
                    : ronda.getDisparoMaquina();
            if (disparo.esImpacto()) {
                impactos++;
            }
        }
        return impactos;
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

    public boolean enPreparacion() {
        return estadoBatalla.getNombre() == NombreEstadoBatalla.PREPARACION;
    }

    public List<Barco> getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() throws IngresoInvalidoException {
        return estadoBatalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc();
    }

    protected List<Barco> ejecutarGetBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc()
            throws IngresoInvalidoException {
        return jugadorHumano.getBarcosNoDesplegadosOrdenadosPorTamanioDesc();
    }

    public Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        return estadoBatalla.getProximoBarcoParaDesplegar();
    }

    protected Barco ejecutarGetProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        return jugadorHumano.getProximoBarcoParaDesplegar();
    }

    public Barco ubicarProximoBarcoHumano(int y, int x, Orientacion orientacion) throws IngresoInvalidoException {
        return estadoBatalla.ubicarProximoBarcoHumano(y, x, orientacion);
    }

    protected Barco ejecutarUbicarProximoBarcoHumano(int y, int x, Orientacion orientacion)
            throws IngresoInvalidoException {
        return jugadorHumano.ubicarProximoBarcoHumano(y, x, orientacion);
    }

    public List<Celda> getCeldasConBarcosHumanos() throws IngresoInvalidoException {
        return estadoBatalla.getCeldasDeOceanoConBarco();
    }

    protected List<Celda> ejecutarGetCeldasConBarcosHumanos() throws IngresoInvalidoException {
        return jugadorHumano.getCeldasDeOceanoConBarco();
    }

}
