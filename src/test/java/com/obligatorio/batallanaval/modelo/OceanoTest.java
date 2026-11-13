package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class OceanoTest {

    @Test
    void aceptaDimensionesMinimasYMaximas() {
        assertDoesNotThrow(() -> new Oceano(6, 6).validar());
        assertDoesNotThrow(() -> new Oceano(12, 12).validar());
    }

    @Test
    void rechazaDimensionesMenoresAMinimo() {
        assertThrows(IngresoInvalidoException.class, () -> new Oceano(5, 6).validar());
        assertThrows(IngresoInvalidoException.class, () -> new Oceano(6, 5).validar());
    }

    @Test
    void rechazaDimensionesNegativasOCeroConMensajeDeRango() {
        IngresoInvalidoException error = assertThrows(IngresoInvalidoException.class,
                () -> new Oceano(-1, 6).validar());
        assertTrue(error.getMessage().contains("horizontales"));
        error = assertThrows(IngresoInvalidoException.class, () -> new Oceano(6, 0).validar());
        assertTrue(error.getMessage().contains("verticales"));
    }

    @Test
    void rechazaDimensionesMayoresAMaximo() {
        assertThrows(IngresoInvalidoException.class, () -> new Oceano(13, 6).validar());
        assertThrows(IngresoInvalidoException.class, () -> new Oceano(6, 13).validar());
    }

    @Test
    void ubicaBarcoHorizontalEnCeldasConsecutivas() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Barco barco = crearBarco("Destructor", 3);

        oceano.desplegarProximoBarco(barco, 1, 2, Orientacion.HORIZONTAL);

        assertEquals(3, oceano.getCeldasConBarcos().size());
        assertEquals(1, oceano.getBarcosDesplegados().size());
        assertEquals(barco, oceano.getBarcosDesplegados().get(0));
    }

    @Test
    void ubicaBarcoVerticalEnCeldasConsecutivas() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Barco barco = crearBarco("Submarino", 2);

        oceano.desplegarProximoBarco(barco, 2, 1, Orientacion.VERTICAL);

        assertEquals(2, oceano.getCeldasConBarcos().size());
        assertEquals(1, oceano.getBarcosDesplegados().size());
    }

    @Test
    void permiteUbicarBarcoHastaElBordeDelOceano() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Barco barco = crearBarco("Acorazado", 3);

        oceano.desplegarProximoBarco(barco, 5, 3, Orientacion.HORIZONTAL);

        assertEquals(3, oceano.getCeldasConBarcos().size());
    }

    @Test
    void rechazaBarcoQueQuedaFueraDelOceano() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Barco barcoHorizontal = crearBarco("Destructor", 2);
        Barco barcoVertical = crearBarco("Submarino", 2);

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarProximoBarco(barcoHorizontal, 0, 5, Orientacion.HORIZONTAL));
        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarProximoBarco(barcoVertical, 5, 0, Orientacion.VERTICAL));
        assertEquals(0, oceano.getCeldasConBarcos().size());
    }

    @Test
    void rechazaSuperposicionDeBarcos() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        oceano.desplegarProximoBarco(crearBarco("Acorazado", 3), 1, 1, Orientacion.HORIZONTAL);

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarProximoBarco(crearBarco("Destructor", 1), 1, 2,
                        Orientacion.HORIZONTAL));

        assertEquals(3, oceano.getCeldasConBarcos().size());
    }

    @Test
    void rechazaBarcosAdyacentesHorizontalmente() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        oceano.desplegarProximoBarco(crearBarco("Destructor", 1), 1, 1, Orientacion.HORIZONTAL);

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarProximoBarco(crearBarco("Submarino", 2), 1, 2,
                        Orientacion.HORIZONTAL));
    }

    @Test
    void rechazaBarcosAdyacentesDiagonalmente() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        oceano.desplegarProximoBarco(crearBarco("Destructor", 1), 1, 1, Orientacion.HORIZONTAL);

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarProximoBarco(crearBarco("Destructor 2", 1), 2, 2,
                        Orientacion.HORIZONTAL));
    }

    @Test
    void permiteUbicarBarcosSeparadosPorUnaCeldaDeAgua() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        oceano.desplegarProximoBarco(crearBarco("Destructor", 1), 1, 1, Orientacion.HORIZONTAL);

        oceano.desplegarProximoBarco(crearBarco("Submarino", 2), 1, 3, Orientacion.HORIZONTAL);

        assertEquals(3, oceano.getCeldasConBarcos().size());
        assertEquals(2, oceano.getBarcosDesplegados().size());
    }

    @Test
    void despliegaAutomaticamenteUnaFlotaValidaSinQueLosBarcosSeToquen()
            throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Barco acorazado = crearBarco("Acorazado", 3);
        Barco submarino = crearBarco("Submarino", 2);

        oceano.desplegarFlotaAleatoriamente(Arrays.asList(acorazado, submarino));

        assertEquals(5, oceano.getCeldasConBarcos().size());
        assertEquals(2, oceano.getBarcosDesplegados().size());
        assertTrue(oceano.getBarcosDesplegados().contains(acorazado));
        assertTrue(oceano.getBarcosDesplegados().contains(submarino));
        assertBarcosSeparados(oceano.getCeldasConBarcos());
    }

    @Test
    void rechazaDespliegueAutomaticoConListaDeBarcosNull() {
        Oceano oceano = new Oceano(6, 6);

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarFlotaAleatoriamente(null));
        assertEquals(0, oceano.getCeldasConBarcos().size());
    }

    @Test
    void rechazaDespliegueAutomaticoConUnBarcoNull() {
        Oceano oceano = new Oceano(6, 6);

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarFlotaAleatoriamente(Arrays.asList((Barco) null)));
        assertEquals(0, oceano.getCeldasConBarcos().size());
    }

    @Test
    void rechazaDespliegueAutomaticoCuandoLaFlotaNoEntraEnElOceano() {
        Oceano oceano = new Oceano(6, 6);
        List<Barco> barcos = Arrays.asList(crearBarco("Portaaviones", 7));

        assertThrows(IngresoInvalidoException.class,
                () -> oceano.desplegarFlotaAleatoriamente(barcos));
        assertEquals(0, oceano.getCeldasConBarcos().size());
    }

    private Barco crearBarco(String nombre, int tamanio) {
        return new Barco(new CategoriaBarco(nombre, tamanio));
    }

    private void assertBarcosSeparados(List<Celda> celdasConBarcos) {
        for (int i = 0; i < celdasConBarcos.size(); i++) {
            Celda primera = celdasConBarcos.get(i);
            for (int j = i + 1; j < celdasConBarcos.size(); j++) {
                Celda segunda = celdasConBarcos.get(j);
                if (primera.getBarco() != segunda.getBarco()) {
                    int diferenciaFilas = Math.abs(primera.getFila() - segunda.getFila());
                    int diferenciaColumnas = Math.abs(primera.getColumna() - segunda.getColumna());
                    assertTrue(diferenciaFilas > 1 || diferenciaColumnas > 1,
                            "Dos barcos distintos no deben ocupar celdas adyacentes");
                }
            }
        }
    }
}
