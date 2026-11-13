package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class BatallaTest {

    @Test
    void laBatallaEmpiezaEnPreparacionYRondaUno() throws IngresoInvalidoException {
        Batalla batalla = crearBatalla();

        assertEquals(NombreEstadoBatalla.PREPARACION, batalla.getEstadoBatalla());
        assertEquals(1, batalla.ronda());
    }

    @Test
    void librarBatallaSinBarcosUbicadosLanza() throws IngresoInvalidoException {
        Batalla batalla = crearBatalla();

        IngresoInvalidoException error = assertThrows(IngresoInvalidoException.class, () -> batalla.librarBatalla());

        assertEquals("Debe posicionar todos sus barcos primero", error.getMessage());
        assertEquals(NombreEstadoBatalla.PREPARACION, batalla.getEstadoBatalla());
    }

    @Test
    void librarBatallaConTodosLosBarcosUbicadosPasaACombate() throws IngresoInvalidoException {
        Batalla batalla = crearBatalla();
        batalla.ubicarProximoBarcoHumano(3, 3, Orientacion.HORIZONTAL);

        batalla.librarBatalla();

        assertEquals(NombreEstadoBatalla.COMBATE, batalla.getEstadoBatalla());
    }

    @Test
    void noSePuedeDispararEnPreparacion() throws IngresoInvalidoException {
        Batalla batalla = crearBatalla();

        assertThrows(IngresoInvalidoException.class, () -> batalla.gestionarRonda(0, 0));
    }

    @Test
    void cadaRondaTieneDisparoHumanoYRespuestaDeLaMaquina() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(3, 3);

        batalla.gestionarRonda(0, 0);

        assertEquals(1, batalla.getCeldasConImpactoAguaMaquina().size());
        assertEquals(1, batalla.getCeldasConImpactoAguaHumano().size());
        assertEquals(2, batalla.ronda());
    }

    @Test
    void siLaRondaTerminaLaBatallaLaMaquinaNoDispara() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(3, 3);

        batalla.gestionarRonda(5, 5);

        assertEquals(NombreEstadoBatalla.PERDIDA, batalla.getEstadoBatalla());
        assertEquals(0, batalla.getCeldasConImpactoAguaHumano().size());
        assertEquals(2, batalla.ronda());
    }

    @Test
    void laMaquinaHundeLaFlotaHumanaYLaBatallaQuedaGanada() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(0, 0);

        batalla.gestionarRonda(1, 1);

        assertEquals(NombreEstadoBatalla.GANADA, batalla.getEstadoBatalla());
        assertTrue(batalla.getBajasMaquina().isEmpty());
    }

    @Test
    void elHumanoHundeLaFlotaMaquinaYLaBatallaQuedaPerdida() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(3, 3);

        batalla.gestionarRonda(5, 5);

        assertEquals(NombreEstadoBatalla.PERDIDA, batalla.getEstadoBatalla());
        assertEquals(List.of(1), batalla.getBajasMaquina());
    }

    @Test
    void noSePuedeDispararDosVecesALaMismaCeldaEnRondasDistintas() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(3, 3);
        batalla.gestionarRonda(0, 0);

        assertThrows(IngresoInvalidoException.class, () -> batalla.gestionarRonda(0, 0));
        assertEquals(2, batalla.ronda());
    }

    @Test
    void lasBajasSeRegistranEnOrdenCronologico() throws IngresoInvalidoException {
        Batalla batalla = batallaConDosBarcosMaquina();

        batalla.gestionarRonda(5, 4);
        batalla.gestionarRonda(5, 5);
        batalla.gestionarRonda(0, 5);

        assertEquals(List.of(2, 1), batalla.getBajasMaquina());
        assertEquals(NombreEstadoBatalla.PERDIDA, batalla.getEstadoBatalla());
    }

    @Test
    void enBatallaGanadaNoSePuedeDispararNiLibrarDeNuevo() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(0, 0);
        batalla.gestionarRonda(1, 1);
        assertEquals(NombreEstadoBatalla.GANADA, batalla.getEstadoBatalla());

        assertThrows(IngresoInvalidoException.class, () -> batalla.gestionarRonda(2, 2));
        assertThrows(IngresoInvalidoException.class, () -> batalla.librarBatalla());
        assertEquals(NombreEstadoBatalla.GANADA, batalla.getEstadoBatalla());
    }

    @Test
    void enBatallaPerdidaNoSePuedeDispararNiLibrarDeNuevo() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(3, 3);
        batalla.gestionarRonda(5, 5);
        assertEquals(NombreEstadoBatalla.PERDIDA, batalla.getEstadoBatalla());

        assertThrows(IngresoInvalidoException.class, () -> batalla.gestionarRonda(0, 0));
        assertThrows(IngresoInvalidoException.class, () -> batalla.librarBatalla());
        assertEquals(NombreEstadoBatalla.PERDIDA, batalla.getEstadoBatalla());
        assertEquals(List.of(1), batalla.getBajasMaquina());
    }

    @Test
    void elContadorDeRondaSoloAumentaAlTerminarElTurnoDelHumano() throws IngresoInvalidoException {
        Batalla batalla = batallaEnCombate(3, 3);
        assertEquals(1, batalla.ronda());

        batalla.gestionarRonda(0, 0);
        assertEquals(2, batalla.ronda());

        batalla.gestionarRonda(1, 1);
        assertEquals(3, batalla.ronda());
    }

    private Batalla crearBatalla() throws IngresoInvalidoException {
        return new Batalla("Lugar de prueba", new CategoriaTactica("Secuencial"), 6, 6,
                Arrays.asList(new CategoriaBarco("Destructor", 1)),
                new DespliegueFijo(Arrays.asList(new UbicacionBarco(5, 5, Orientacion.HORIZONTAL))));
    }

    private Batalla batallaEnCombate(int filaHumano, int columnaHumano) throws IngresoInvalidoException {
        Batalla batalla = crearBatalla();
        batalla.ubicarProximoBarcoHumano(filaHumano, columnaHumano, Orientacion.HORIZONTAL);
        batalla.librarBatalla();
        return batalla;
    }

    private Batalla batallaConDosBarcosMaquina() throws IngresoInvalidoException {
        Batalla batalla = new Batalla("Lugar dos barcos", new CategoriaTactica("Secuencial"), 6, 6,
                Arrays.asList(new CategoriaBarco("Submarino", 2), new CategoriaBarco("Destructor", 1)),
                new DespliegueFijo(Arrays.asList(
                        new UbicacionBarco(5, 4, Orientacion.HORIZONTAL),
                        new UbicacionBarco(0, 5, Orientacion.HORIZONTAL))));
        batalla.ubicarProximoBarcoHumano(2, 2, Orientacion.VERTICAL);
        batalla.ubicarProximoBarcoHumano(4, 4, Orientacion.HORIZONTAL);
        batalla.librarBatalla();
        return batalla;
    }
}
