package com.obligatorio.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.observador.Observable;

public class Batalla extends Observable {

    public enum Eventos {
        modificacionEnBatalla,

    };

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
        this.lugar = lugar;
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

    private Celda getUltimaPosicionDisparadaMaquina() {
        if (rondas.isEmpty()) {
            return null;
        }
        return rondas.getLast().getPosicionDisparadaPorMaquina();
    }

    protected NombreEstadoBatalla determinarResultado() {
        return reglaVictoria.determinarEstado(
                calcularPartesSanasFlotaHumana(),
                calcularPartesSanasFlotaMaquina());
    }

    // ******************* Métodos relacionados con los estados
    // *********************

    protected void cambiarEstado(EstadoBatalla estadoBatalla) {
        this.estadoBatalla = estadoBatalla;
        notificar(Eventos.modificacionEnBatalla);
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
        Barco barco = jugadorHumano.ubicarProximoBarco(fila, columna, orientacion);
        notificar(Eventos.modificacionEnBatalla);
        return barco;
    }

    public void librarBatalla() throws IngresoInvalidoException {
        estadoBatalla.librarBatalla();
    }

    protected void ejecutarLibrarBatalla() throws IngresoInvalidoException {
        batallaEnCondicionParaIniciar();
    }

    public List<Celda> getCeldasMaquinaReveladas() {
        return estadoBatalla.getCeldasMaquinaReveladas();
    }

    protected List<Celda> ejecutarGetCeldasMaquinaReveladas() {
        return jugadorMaquina.getCeldasDeOceanoConBarcoSano();
    }

    // synchronized: el servidor atiende cada request en un hilo distinto. Si dos
    // navegadores disparan a la vez, este lock hace que una ronda se procese completa
    // antes de empezar la otra, así el primer disparo registrado es el que cuenta.
    public synchronized void gestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        estadoBatalla.gestionarRonda(fila, columna);
    }

    protected void ejecutarGestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        Celda ultimaPosicionMaquina = getUltimaPosicionDisparadaMaquina();
        registrarDisparoHumano(fila, columna);
        if (determinarResultado() == NombreEstadoBatalla.COMBATE) {
            registrarDisparoMaquina(ultimaPosicionMaquina);
        }
        notificar(Eventos.modificacionEnBatalla);
    }

    private void registrarDisparoHumano(int fila, int columna) throws IngresoInvalidoException {
        agregarRonda(getCeldaDeOceanoMaquina(fila, columna));
    }

    private void registrarDisparoMaquina(Celda ultimaPosicionMaquina) throws IngresoInvalidoException {
        rondas.getLast().setDisparoMaquina(
                jugadorMaquina.obtenerPosicionProximoDisparo(jugadorHumano.getOceano(), ultimaPosicionMaquina));
    }

}
