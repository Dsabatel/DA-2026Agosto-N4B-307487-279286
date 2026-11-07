package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class EstadoEnCombate extends EstadoBatalla {

    public EstadoEnCombate(Batalla batalla) {
        super(batalla, NombreEstadoBatalla.COMBATE);
    }

    @Override
    public List<Barco> getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en combate, no se pueden obtener barcos no desplegados");
    }

    @Override
    public Barco getProximoBarcoParaDesplegar() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en combate, no se pueden obtener el proximo barco para desplegar");
    }

    @Override
    public Barco ubicarProximoBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Batalla en combate, no se puede ubicar el barco en el oceano");
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("La batalla ya está en combate");
    }

    @Override
    public void gestionarRonda(int fila, int columna) throws IngresoInvalidoException {
        getBatalla().ejecutarGestionarRonda(fila, columna);
        finalizarSiHayGanador();
    }

    private void finalizarSiHayGanador() {
        NombreEstadoBatalla resultado = getBatalla().determinarResultado();
        if (resultado == NombreEstadoBatalla.GANADA) {
            getBatalla().cambiarEstado(new EstadoGanada(getBatalla()));
        } else if (resultado == NombreEstadoBatalla.PERDIDA) {
            getBatalla().cambiarEstado(new EstadoPerdida(getBatalla()));
        }
    }
}
