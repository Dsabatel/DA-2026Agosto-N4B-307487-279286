package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoPerdida extends EstadoBatalla {

    public EstadoPerdida(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.PERDIDA);
    }

    @Override
    public void enCombate() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla perdida, no se puede volver a combate");
    }

    @Override
    public void finalizarComoGanada() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está perdida");
    }

    @Override
    public void finalizarComoPerdida() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla ya está perdida");
    }

    @Override
    public List<Barco> getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla perdida, no se pueden obtener barcos no desplegados");
    }

    @Override
    public Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla perdida, no se pueden obtener el proximo barco para desplegar");
    }

    @Override
    public Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla perdida, no se puede ubicar el barco en el oceano");
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("La batalla ya finalizó");
    }

    @Override
    public void gestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla perdida, no es posible disparar");
    }
}
