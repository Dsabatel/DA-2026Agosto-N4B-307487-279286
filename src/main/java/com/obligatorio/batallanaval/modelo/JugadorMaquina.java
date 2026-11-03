package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;

    public JugadorMaquina(CategoriaTactica categoriaTactica, int x, int y, List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {
        super(x, y, categoriasBarcoFlota);
        tactica = FabricaTactica.crearTactica(categoriaTactica);
    }

    @Override
    public void validar() throws IngresoInvalidoException {
        super.validar();
        validarTactica();
    }

    public Celda obtenerPosicionProximoDisparo(Celda celda) {
        return tactica.obtenerPosicionProximoDisparo(celda);
    }

    private void validarTactica() throws IngresoInvalidoException {
        if (tactica == null)
            throw new IngresoInvalidoException("Jugador Máquina inválido, táctica inválida");
    }

    public void desplegarFlota() throws IngresoInvalidoException {
        getOceano().desplegarFlotaAleatoriamente(
                getBarcosNoDesplegadosOrdenadosPorTamanioDesc());
    }

}
