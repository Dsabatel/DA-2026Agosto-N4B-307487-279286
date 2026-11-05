package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;
    private EstrategiaDespliegue estrategiaDespliegue;

    public JugadorMaquina(CategoriaTactica categoriaTactica, int columnas, int filas,
            List<CategoriaBarco> categoriasBarcoFlota, EstrategiaDespliegue estrategiaDespliegue)
            throws IngresoInvalidoException {
        super(columnas, filas, categoriasBarcoFlota);
        tactica = FabricaTactica.crearTactica(categoriaTactica);
        this.estrategiaDespliegue = estrategiaDespliegue;
    }

    @Override
    public void validar() throws IngresoInvalidoException {
        super.validar();
        validarTactica();
    }

    public Celda obtenerPosicionProximoDisparo(Oceano oceanoObjetivo, Celda ultimaPosicion)
            throws IngresoInvalidoException {
        return tactica.obtenerPosicionProximoDisparo(oceanoObjetivo, ultimaPosicion);
    }

    private void validarTactica() throws IngresoInvalidoException {
        if (tactica == null)
            throw new IngresoInvalidoException("Jugador Máquina inválido, táctica inválida");
    }

    public void desplegarFlota() throws IngresoInvalidoException {
        estrategiaDespliegue.desplegar(this);
    }

}
