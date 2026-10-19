package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

class CategoriaTacticaTest {

    private final Fachada fachada = Fachada.getInstancia();

    @Test
    void permiteAgregarUnaCategoriaTacticaConNombreValido() {
        String nombre = "Tactica-test";

        CategoriaTactica categoria = assertDoesNotThrow(
                () -> fachada.agregarCategoriaTactica(nombre));

        assertEquals(nombre, categoria.getNombre());

        assertNotNull(categoria);

        // Test para saber si el dato ya existe en la lista.
        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaTactica(nombre));
    }

    @Test
    void rechazaNombreNull() {
        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaTactica(null));
    }

    @Test
    void rechazaNombreConEspaciosEnBlanco() {
        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaTactica("   "));
    }

    @Test
    void rechazaNombreVacio() {
        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarCategoriaTactica(""));
    }
}
