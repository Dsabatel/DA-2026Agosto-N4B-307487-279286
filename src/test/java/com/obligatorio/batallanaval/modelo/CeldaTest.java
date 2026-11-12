package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class CeldaTest {

    @Test
    void noSePuedeDispararDosVecesLaMismaCelda() throws IngresoInvalidoException {
        Celda celda = new Celda(2, 3);
        celda.registrarDisparo(new Disparo(celda));

        assertThrows(IngresoInvalidoException.class, () -> celda.registrarDisparo(new Disparo(celda)));
    }

    @Test
    void unDisparoEnUnaCeldaSinBarcoEsAgua() throws IngresoInvalidoException {
        Celda celda = new Celda(0, 0);
        celda.registrarDisparo(new Disparo(celda));

        assertTrue(celda.fueDisparada());
        assertTrue(celda.esAgua());
        assertFalse(celda.esImpacto());
    }

    @Test
    void unaCeldaConFilaONegativaNoEsValida() {
        assertThrows(IngresoInvalidoException.class, () -> new Celda(-1, 0).validar());
        assertThrows(IngresoInvalidoException.class, () -> new Celda(0, -1).validar());
    }
}
