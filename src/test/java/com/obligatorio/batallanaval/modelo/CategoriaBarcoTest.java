package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

class CategoriaBarcoTest {

    private final Fachada fachada = Fachada.getInstancia();

    @Test
    void permiteAgregarUnaCategoriaConTamanioPositivo() {
        String nombre = "barco-test";

        CategoriaBarco categoria = assertDoesNotThrow(
                () -> fachada.agregarCategoriaBarco(nombre, 1));

        assertEquals(nombre, categoria.getNombre());

        // Test para saber si el dato ya existe en la lista.
        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaBarco(nombre, 1));
    }

    @Test
    void rechazaUnTamanioNegativo() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaBarco("barco-negativo", -1));
    }

    @Test
    void rechazaTamanioCero() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaBarco("barco-cero", 0));
    }

    @Test
    void rechazaNombreNull() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaBarco(null, 1));
    }

    @Test
    void rechazaNombreConEspaciosEnBlanco() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaBarco("   ", 1));
    }

    @Test
    void rechazaNombreVacio() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaBarco("", 1));
    }
}
