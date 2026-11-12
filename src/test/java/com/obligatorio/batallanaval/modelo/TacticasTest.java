package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class TacticasTest {

    @Test
    void secuencialIniciaEnLaCeldaCeroCero() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Celda primera = new Secuencial().obtenerPosicionProximoDisparo(oceano, null);

        assertEquals(0, primera.getFila());
        assertEquals(0, primera.getColumna());
    }

    @Test
    void secuencialAvanzaUnaColumnaPorDisparo() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Celda siguiente = new Secuencial().obtenerPosicionProximoDisparo(oceano, oceano.getCelda(0, 0));

        assertEquals(0, siguiente.getFila());
        assertEquals(1, siguiente.getColumna());
    }

    @Test
    void secuencialPasaALaSiguienteFilaAlTerminarLaActual() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Celda siguiente = new Secuencial().obtenerPosicionProximoDisparo(oceano, oceano.getCelda(0, 5));

        assertEquals(1, siguiente.getFila());
        assertEquals(0, siguiente.getColumna());
    }

    @Test
    void espiralIniciaEnElCentroDelOceano() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Celda primera = new Espiral().obtenerPosicionProximoDisparo(oceano, null);

        assertEquals(3, primera.getFila());
        assertEquals(3, primera.getColumna());
    }

    @Test
    void espiralRecorreTodasLasCeldasSinRepetirlas() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 8);
        Espiral espiral = new Espiral();
        boolean[][] visitadas = new boolean[8][6];

        Celda actual = espiral.obtenerPosicionProximoDisparo(oceano, null);
        marcarVisitada(visitadas, actual);
        for (int i = 1; i < 6 * 8; i++) {
            actual = espiral.obtenerPosicionProximoDisparo(oceano, actual);
            assertFalse(visitadas[actual.getFila()][actual.getColumna()]);
            marcarVisitada(visitadas, actual);
        }
    }

    @Test
    void cazaAtaqueDisparaACeldaSinDispararSiNoHayImpactos() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        Celda disparo = new CazaAtaque().obtenerPosicionProximoDisparo(oceano, null);

        assertTrue(oceano.estaDentro(disparo.getFila(), disparo.getColumna()));
        assertFalse(disparo.fueDisparada());
    }

    @Test
    void cazaAtaqueDisparaAUnaCeldaAdyacenteAlImpacto() throws IngresoInvalidoException {
        Oceano oceano = new Oceano(6, 6);
        oceano.desplegarProximoBarco(new Barco(new CategoriaBarco("Submarino", 2)), 2, 2,
                Orientacion.HORIZONTAL);
        Celda impacto = oceano.getCelda(2, 2);
        impacto.registrarDisparo(new Disparo(impacto));

        Celda siguiente = new CazaAtaque().obtenerPosicionProximoDisparo(oceano, impacto);

        int distancia = Math.abs(siguiente.getFila() - impacto.getFila())
                + Math.abs(siguiente.getColumna() - impacto.getColumna());
        assertEquals(1, distancia);
        assertFalse(siguiente.fueDisparada());
    }

    @Test
    void fabricaCreaLaTacticaSecuencial() throws IngresoInvalidoException {
        Tactica tactica = FabricaTactica.crearTactica(new CategoriaTactica("Secuencial"));

        assertTrue(tactica instanceof Secuencial);
    }

    @Test
    void fabricaCreaLaTacticaEspiral() throws IngresoInvalidoException {
        Tactica tactica = FabricaTactica.crearTactica(new CategoriaTactica("Espiral"));

        assertTrue(tactica instanceof Espiral);
    }

    @Test
    void fabricaCreaLaTacticaCazaAtaque() throws IngresoInvalidoException {
        Tactica tactica = FabricaTactica.crearTactica(new CategoriaTactica("Caza y ataque"));

        assertTrue(tactica instanceof CazaAtaque);
    }

    @Test
    void fabricaRechazaUnaCategoriaNula() {
        assertThrows(IngresoInvalidoException.class, () -> FabricaTactica.crearTactica(null));
    }

    @Test
    void fabricaRechazaUnaTacticaDesconocida() {
        assertThrows(IngresoInvalidoException.class,
                () -> FabricaTactica.crearTactica(new CategoriaTactica("Torpedo")));
    }

    private void marcarVisitada(boolean[][] visitadas, Celda celda) {
        visitadas[celda.getFila()][celda.getColumna()] = true;
    }
}
