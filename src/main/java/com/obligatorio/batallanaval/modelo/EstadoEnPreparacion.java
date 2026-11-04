package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoEnPreparacion extends EstadoBatalla {

    public EstadoEnPreparacion(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.PREPARACION);
    }

    @Override
    public void enCombate() {
        getBatalla().cambiarEstado(new EstadoEnCombate(getBatalla()));
    }

    @Override
    public void finalizarComoGanada() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en preparación, no es posible finalizar");
    }

    @Override
    public void finalizarComoPerdida() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en preparación, no es posible finalizar");
    }

    @Override
    public List<Barco> getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() throws IngresoInvalidoException {
        return getBatalla().ejecutarGetBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc();
    }

    @Override
    public Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        return getBatalla().ejecutarGetProximoBarcoParaDesplegar();
    }

    @Override
    public Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion) throws IngresoInvalidoException {
        return getBatalla().ejecutarUbicarProximoBarcoHumano(fila, columna, orientacion);
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        getBatalla().ejecutarLibrarBatalla();
    }

    @Override
    public void gestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en preparación, no es posible disparar");
    }
}
