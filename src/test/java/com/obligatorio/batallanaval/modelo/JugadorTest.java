package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class JugadorTest {

    @Test
    void aceptaUnaFlotaConDensidadMenorAUnCuartoDelOceano() throws IngresoInvalidoException {
        // 8 celdas de barco sobre 36 celdas: 0.22 < 0.25
        JugadorHumano jugador = new JugadorHumano(6, 6, Arrays.asList(
                new CategoriaBarco("Acorazado", 4),
                new CategoriaBarco("Submarino", 2),
                new CategoriaBarco("Submarino", 2)));

        assertDoesNotThrow(() -> jugador.validar());
    }

    @Test
    void rechazaUnaFlotaConDensidadDeUnCuartoDelOceano() throws IngresoInvalidoException {
        // 9 celdas de barco sobre 36 celdas: 0.25 exacto, no es menor a 0.25
        JugadorHumano jugador = new JugadorHumano(6, 6, Arrays.asList(
                new CategoriaBarco("Acorazado", 4),
                new CategoriaBarco("Crucero", 3),
                new CategoriaBarco("Submarino", 2)));

        assertThrows(IngresoInvalidoException.class, () -> jugador.validar());
    }

    @Test
    void rechazaUnOceanoConMenosCeldasDelMinimoPorDimension() throws IngresoInvalidoException {
        JugadorHumano jugador = new JugadorHumano(5, 6, Arrays.asList(new CategoriaBarco("Destructor", 1)));

        assertThrows(IngresoInvalidoException.class, () -> jugador.validar());
    }
}
