package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class RondaTest {

    @Test
    void elHumanoNoPuedeDispararDosVecesLaMismaCelda() throws IngresoInvalidoException {
        Celda celda = new Celda(1, 1);
        new Ronda(celda);

        assertThrows(IngresoInvalidoException.class, () -> new Ronda(celda));
    }

    @Test
    void laMaquinaNoPuedeDispararDosVecesLaMismaCelda() throws IngresoInvalidoException {
        Ronda ronda = new Ronda(new Celda(0, 0));
        Celda celdaDelHumano = new Celda(4, 4);
        ronda.setDisparoMaquina(celdaDelHumano);

        assertThrows(IngresoInvalidoException.class, () -> ronda.setDisparoMaquina(celdaDelHumano));
    }

    @Test
    void sinDisparoDeLaMaquinaNoHayPosicionDisparada() throws IngresoInvalidoException {
        Ronda ronda = new Ronda(new Celda(0, 0));

        assertNull(ronda.getPosicionDisparadaPorMaquina());
    }
}
