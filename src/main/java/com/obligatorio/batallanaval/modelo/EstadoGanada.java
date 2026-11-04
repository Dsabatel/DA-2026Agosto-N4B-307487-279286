package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoGanada extends EstadoBatalla {

    public EstadoGanada(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.GANADA);
    }

    @Override
    public void enCombate() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ganada, no se puede volver a combate");
    }

    @Override
    public void finalizarComoGanada() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está ganada");
    }

    @Override
    public void finalizarComoPerdida() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está ganada");
    }

    @Override
    public List<Barco> getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ganada, no se pueden obtener barcos no desplegados");
    }

    @Override
    public Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ganada, no se pueden obtener el proximo barco para desplegar");
    }

    @Override
    public Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ganada, no se puede ubicar el barco en el oceano");
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("La batalla ya finalizó");
    }

    @Override
    public List<Celda> getCeldasMaquinaReveladas() {
        return getBatalla().ejecutarGetCeldasMaquinaReveladas();
    }

    @Override
    public void gestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ganada, no es posible disparar");
    }
}
