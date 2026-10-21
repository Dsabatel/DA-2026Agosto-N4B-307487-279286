package com.obligatorio.batallanaval.modelo;

import java.util.List;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;

    public JugadorMaquina(CategoriaTactica categoriaTactica, int x, int y, List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {
        super(x, y, categoriasBarcoFlota);
        tactica = FabricaTactica.crearTactica(categoriaTactica);
    }

    public Tactica getTactica() {
        return tactica;
    }

    @Override
    public void validar() throws IngresoInvalidoException {
        super.validar();
        validarTactica();
    }

    private void validarTactica() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(tactica))
            throw new IngresoInvalidoException("Jugador Máquina inválido, táctica inválida");
        // TODO Que se podria validar de la tactica, en la tactica que implique hacer:
        // tactica.validar()
    }

}
