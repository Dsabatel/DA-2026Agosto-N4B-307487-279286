package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

// CU02 parte 1: prueba el flujo normal y los flujos alternativos del paso 3
// (lugar vacío, lugar repetido, océano, cantidad por tipo, flota vacía y densidad).
class BatallaTest {

    private final Fachada fachada = Fachada.getInstancia();

    // Se crean sin pasar por la fachada para no chocar con los datos precargados.
    private final CategoriaTactica secuencial = new CategoriaTactica("Secuencial");
    private final CategoriaBarco portaaviones = new CategoriaBarco("Portaaviones", 5);
    private final CategoriaBarco acorazado = new CategoriaBarco("Acorazado", 4);
    private final CategoriaBarco destructor = new CategoriaBarco("Destructor", 1);

    // Arma la flota repitiendo la categoría tantas veces como la cantidad indicada.
    private List<CategoriaBarco> crearFlota(CategoriaBarco categoria, int cantidad) {
        List<CategoriaBarco> flota = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            flota.add(categoria);
        }
        return flota;
    }

    @Test
    void permiteAgregarUnaBatallaConDatosValidos() {
        String lugar = "Batalla-test";
        List<CategoriaBarco> flota = crearFlota(portaaviones, 1);
        flota.add(acorazado);

        Batalla batalla = assertDoesNotThrow(
                () -> fachada.agregarBatalla(lugar, secuencial, 10, 10, flota));

        assertEquals(lugar, batalla.getLugar());
    }

    @Test
    void asignaLugarAleatorioDeSeisMayusculasSiElLugarEstaVacio() {

        Batalla batalla = assertDoesNotThrow(
                () -> fachada.agregarBatalla("", secuencial, 10, 10, crearFlota(destructor, 2)));

        assertTrue(batalla.getLugar().matches("[A-Z]{6}"),
                "Se esperaban 6 letras mayúsculas pero se obtuvo: " + batalla.getLugar());
    }

    @Test
    void rechazaLugarRepetido() {
        String lugar = "Batalla-repetida-test";

        assertDoesNotThrow(
                () -> fachada.agregarBatalla(lugar, secuencial, 10, 10, crearFlota(destructor, 2)));

        // Test para saber si el lugar ya existe, sin importar mayúsculas.
        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarBatalla(lugar.toUpperCase(), secuencial, 10, 10, crearFlota(destructor, 2)));
    }

    @Test
    void rechazaOceanoConMenosDeSeisCeldas() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarBatalla("Oceano-chico-test", secuencial, 5, 10, crearFlota(destructor, 1)));
    }

    @Test
    void rechazaOceanoConMasDeDoceCeldas() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarBatalla("Oceano-grande-test", secuencial, 10, 13, crearFlota(destructor, 1)));
    }

    @Test
    void rechazaMasDeSeisBarcosDeUnaMismaCategoria() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarBatalla("Siete-barcos-test", secuencial, 12, 12, crearFlota(destructor, 7)));
    }

    @Test
    void rechazaFlotaSinBarcos() {

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarBatalla("Flota-vacia-test", secuencial, 10, 10, new ArrayList<>()));
    }

    @Test
    void rechazaDensidadDeOcupacionDelVeinticincoPorCiento() {
        // 6x6 = 36 celdas y la flota ocupa 5 + 4 = 9 celdas: 9 / 36 = 0.25 (debe ser menor).
        List<CategoriaBarco> flota = crearFlota(portaaviones, 1);
        flota.add(acorazado);

        assertThrows(IngresoInvalidoException.class,
                () -> fachada.agregarBatalla("Densidad-test", secuencial, 6, 6, flota));
    }
}
