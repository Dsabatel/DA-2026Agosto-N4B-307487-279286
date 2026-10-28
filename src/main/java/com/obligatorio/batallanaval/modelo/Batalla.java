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

    public NombreEstadoBatalla getEstadoBatalla() {
        return estadoBatalla.getNombre();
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
        if (jugadorHumano == null) {
            throw new IngresoInvalidoException("Batalla inválida, jugador humano null");
        }
        jugadorHumano.validar();
    }

    private void validarJugadorMaquina() throws IngresoInvalidoException {
        if (jugadorMaquina == null) {
            throw new IngresoInvalidoException("Batalla inválida, jugador máquina null");
        }
        jugadorMaquina.validar();
    }

    private void validarLugar() throws IngresoInvalidoException {
        if (lugar == null || lugar.isBlank()) {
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

    public List<Celda> getCeldasConBarcosHumanos() throws IngresoInvalidoException {
        return jugadorHumano.getCeldasDeOceanoConBarco();
    }

    public void librarBatalla() throws IngresoInvalidoException {
        if (quedanBarcosPorDesplegarHumano()) {
            throw new IngresoInvalidoException("Debe posicionar todos sus barcos primero");
        }
        if (quedanBarcosPorDesplegarMaquina()) {
            throw new IngresoInvalidoException("Error al posicionar los barcos de la máquina");
        }
        enCombate();
    }

    private boolean quedanBarcosPorDesplegarHumano() {
        return jugadorHumano.quedanBarcosPorDesplegar();
    }

    private boolean quedanBarcosPorDesplegarMaquina() {
        return jugadorMaquina.quedanBarcosPorDesplegar();
    }

    // ******************* Métodos relacionados con los estados
    // *********************

    protected void cambiarEstado(EstadoBatalla estadoBatalla) {
        this.estadoBatalla = estadoBatalla;
    }

    private void enCombate() throws IngresoInvalidoException {
        estadoBatalla.enCombate();
    }

    private void finalizarComoGanada() throws IngresoInvalidoException {
        estadoBatalla.finalizarComoGanada();
    }

    private void finalizarComoPerdida() throws IngresoInvalidoException {
        estadoBatalla.finalizarComoPerdida();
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
}
