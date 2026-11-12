package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class BarcoTest {

    @Test
    void unBarcoSinUbicarNoEstaHundido() {
        Barco barco = new Barco(new CategoriaBarco("Submarino", 2));

        assertFalse(barco.estaHundido());
    }

    @Test
    void elBarcoSeHundeCuandoTodasSusPartesFueronImpactadas() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Barco barco = new Barco(new CategoriaBarco("Submarino", 2));
        oceano.desplegarProximoBarco(barco, 1, 1, Orientacion.HORIZONTAL);

        Celda primeraParte = oceano.getCelda(1, 1);
        primeraParte.registrarDisparo(new Disparo(primeraParte));
        assertFalse(barco.estaHundido());
        assertEquals(1, barco.getPartesSanas());

        Celda segundaParte = oceano.getCelda(1, 2);
        segundaParte.registrarDisparo(new Disparo(segundaParte));
        assertTrue(barco.estaHundido());
        assertEquals(0, barco.getPartesSanas());
    }
}
