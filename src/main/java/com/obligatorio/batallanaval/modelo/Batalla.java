package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class Batalla {

    private static final int RONDA_INICIAL = 1;
    private String lugar;
    private List<Ronda> rondas = new ArrayList<>();
    private EstadoBatalla estadoBatalla;
    private JugadorMaquina jugadorMaquina;
    private JugadorHumano jugadorHumano;
    private ReglaVictoria reglaVictoria;

    public Batalla(String lugar, CategoriaTactica categoriaTactica, int columnas, int filas,
            List<CategoriaBarco> categoriasBarcoFlota, EstrategiaDespliegue estrategiaDespliegueMaquina)
            throws IngresoInvalidoException {
        this.lugar = Utilidad.formatearNombre(lugar);
        estadoBatalla = new EstadoEnPreparacion(this);
        jugadorMaquina = new JugadorMaquina(categoriaTactica, columnas, filas, categoriasBarcoFlota,
                estrategiaDespliegueMaquina);
        jugadorHumano = new JugadorHumano(columnas, filas, categoriasBarcoFlota);
        reglaVictoria = ReglaVictoria.getInstancia();
    }

    public String getLugar() {
        return lugar;
    }

    public NombreEstadoBatalla getEstadoBatalla() {
        return estadoBatalla.getNombre();
    }

    public int getAnchoOceano() {
        return jugadorMaquina.getAnchoOceano();
    }

    public int getAltoOceano() {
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

    public int calcularPartesSanasFlotaHumana() {
        return jugadorHumano.calcularPartesSanasFlota();
    }

    public int calcularPartesSanasFlotaMaquina() {
        return jugadorMaquina.calcularPartesSanasFlota();
    }

    public int calcularTamanioTotalFlota() {
        return jugadorMaquina.calcularTamanioTotalFlota();
    }

    public List<Celda> getCeldasConBarcosHumanos() {
        return jugadorHumano.getCeldasDeOceanoConBarco();
    }

    private void batallaEnCondicionParaIniciar() throws IngresoInvalidoException {
        if (quedanBarcosPorDesplegarHumano()) {
            throw new IngresoInvalidoException("Debe posicionar todos sus barcos primero");
        }
        jugadorMaquina.desplegarFlota();
        if (quedanBarcosPorDesplegarMaquina()) {
            throw new IngresoInvalidoException("Error al posicionar los barcos de la máquina");
        }
    }

    private boolean quedanBarcosPorDesplegarHumano() {
        return jugadorHumano.quedanBarcosPorDesplegar();
    }

    private boolean quedanBarcosPorDesplegarMaquina() {
        return jugadorMaquina.quedanBarcosPorDesplegar();
    }

    public int ronda() {
        return rondas.size() + RONDA_INICIAL;
    }

    public List<Celda> getCeldasConImpactoAguaMaquina() {
        return jugadorMaquina.getCeldasDeOceanoConAgua();
    }

    public List<Celda> getCeldasConImpactoBarcoMaquina() {
        return jugadorMaquina.getCeldasDeOceanoConImpacto();
    }

    public List<Celda> getCeldasConImpactoAguaHumano() {
        return jugadorHumano.getCeldasDeOceanoConAgua();
    }

    public List<Celda> getCeldasConImpactoBarcoHumano() {
        return jugadorHumano.getCeldasDeOceanoConImpacto();
    }

    public List<Celda> getCeldasConPartesSanasBarcoHumano() {
        return jugadorHumano.getCeldasDeOceanoConBarcoSano();
    }

    public List<Integer> getBajasMaquina() {
        List<Integer> bajas = new ArrayList<>();
        for (Ronda ronda : rondas) {
            Barco hundido = ronda.getBarcoHundidoPorHumano();
            if (hundido != null) {
                bajas.add(hundido.getTamanio());
            }
        }
        return bajas;
    }

    private Celda getCeldaDeOceanoMaquina(int fila, int columna) throws IngresoInvalidoException {
        return jugadorMaquina.getCeldaDeOceano(fila, columna);
    }

    private Ronda agregarRonda(Celda celdaMaquina) throws IngresoInvalidoException {
        Ronda rondaNueva = new Ronda(celdaMaquina);
        rondaNueva.validar();
        rondas.add(rondaNueva);
        return rondaNueva;
    }

    private boolean finalizarSiHayGanador() throws IngresoInvalidoException {
        NombreEstadoBatalla resultado = reglaVictoria.determinarEstado(
                calcularPartesSanasFlotaHumana(),
                calcularPartesSanasFlotaMaquina());
        if (resultado == NombreEstadoBatalla.GANADA) {
            finalizarComoGanada();
        } else if (resultado == NombreEstadoBatalla.PERDIDA) {
            finalizarComoPerdida();
        }
        return resultado != NombreEstadoBatalla.COMBATE;
    }

    private Celda getUltimaPosicionDisparadaMaquina() {
        if (rondas.isEmpty()) {
            return null;
        }
        return rondas.getLast().getPosicionDisparadaPorMaquina();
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

    protected List<Barco> ejecutarGetBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() {
        return jugadorHumano.getBarcosNoDesplegadosOrdenadosPorTamanioDesc();
    }

    public Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        return estadoBatalla.getProximoBarcoParaDesplegar();
    }

    protected Barco ejecutarGetProximoBarcoParaDesplegar() {
        return jugadorHumano.getProximoBarcoParaDesplegar();
    }

    public Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        return estadoBatalla.ubicarProximoBarcoHumano(fila, columna, orientacion);
    }

    protected Barco ejecutarUbicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        return jugadorHumano.ubicarProximoBarco(fila, columna, orientacion);
    }

    public void librarBatalla() throws IngresoInvalidoException {
        estadoBatalla.librarBatalla();
    }

    protected void ejecutarLibrarBatalla() throws IngresoInvalidoException {
        batallaEnCondicionParaIniciar();
        enCombate();
    }

    public List<Celda> getCeldasMaquinaReveladas() {
        return estadoBatalla.getCeldasMaquinaReveladas();
    }

    protected List<Celda> ejecutarGetCeldasMaquinaReveladas() {
        return jugadorMaquina.getCeldasDeOceanoConBarcoSano();
    }

    public void gestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        estadoBatalla.gestionarRonda(fila, columna);
    }

    protected void ejecutarGestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        Celda celdaMaquina = getCeldaDeOceanoMaquina(fila, columna);
        Celda ultimaPosicionMaquina = getUltimaPosicionDisparadaMaquina();
        Ronda rondaNueva = agregarRonda(celdaMaquina);
        if (finalizarSiHayGanador()) {
            return;
        }
        rondaNueva.setDisparoMaquina(
                jugadorMaquina.obtenerPosicionProximoDisparo(jugadorHumano.getOceano(), ultimaPosicionMaquina));
        finalizarSiHayGanador();
    }

}
