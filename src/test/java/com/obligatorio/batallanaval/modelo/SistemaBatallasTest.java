package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.SistemaBatallas;

class SistemaBatallasTest {

    @Test
    void buscaUnaBatallaPorLugarIgnorandoMayusculasYEspacios() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        Batalla batalla = crearBatalla(sistema, "Puerto Azul");

        assertSame(batalla, sistema.getBatalla("  PUERTO azul  "));
    }

    @Test
    void devuelveNullSiNoExisteLaBatallaBuscada() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        crearBatalla(sistema, "Puerto Azul");

        assertNull(sistema.getBatalla("Inexistente"));
        assertNull(sistema.getBatalla(null));
        assertNull(sistema.getBatalla("   "));
    }

    @Test
    void rechazaUnLugarQueYaFueUsadoSinImportarMayusculas() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        crearBatalla(sistema, "Puerto Azul");

        IngresoInvalidoException error = assertThrows(IngresoInvalidoException.class,
                () -> crearBatalla(sistema, "PUERTO AZUL"));

        assertEquals("No se puede librar más de una batalla en el mismo lugar, cambie de nombre",
                error.getMessage());
        assertEquals(1, sistema.getBatallas().size());
    }

    @Test
    void buscaUnaBatallaPorPosicionEnLaLista() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        crearBatalla(sistema, "Puerto Azul");
        Batalla segunda = crearBatalla(sistema, "Bahia Sur");

        assertSame(segunda, sistema.getBatallaEnPosicion(1));
    }

    @Test
    void rechazaUnaPosicionFueraDeLaLista() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        crearBatalla(sistema, "Puerto Azul");

        IngresoInvalidoException error = assertThrows(IngresoInvalidoException.class,
                () -> sistema.getBatallaEnPosicion(1));

        assertEquals("La batalla seleccionada no existe", error.getMessage());
    }

    @Test
    void rechazaUnaPosicionNegativa() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        crearBatalla(sistema, "Puerto Azul");

        assertThrows(IngresoInvalidoException.class, () -> sistema.getBatallaEnPosicion(-1));
    }

    @Test
    void generaUnLugarDeSeisLetrasSiNoSeIndicaUno() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        Batalla batalla = crearBatalla(sistema, "   ");

        assertEquals(6, batalla.getLugar().length());
        assertTrue(batalla.getLugar().matches("[A-Z]{6}"));
    }

    @Test
    void elExitoDeLaCampaniaEsCeroSiNoHayBatallasTerminadas() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        crearBatalla(sistema, "En preparacion");
        crearBatallaEnCombate(sistema, "En combate", 0, 0);

        assertEquals(0, sistema.exitoCampania());
    }

    @Test
    void elExitoDeLaCampaniaSeCalculaConLasBatallasGanadasSobreLasTerminadas() throws IngresoInvalidoException {
        SistemaBatallas sistema = new SistemaBatallas();
        Batalla ganada = crearBatallaEnCombate(sistema, "Ganada", 0, 0);
        Batalla perdida = crearBatallaEnCombate(sistema, "Perdida", 3, 3);
        crearBatalla(sistema, "En preparacion");

        // El humano falla y la máquina hunde el único barco humano (GANADA).
        ganada.gestionarRonda(0, 0);
        // El humano hunde el único barco de la máquina (PERDIDA).
        perdida.gestionarRonda(5, 5);

        assertEquals(NombreEstadoBatalla.GANADA, ganada.getEstadoBatalla());
        assertEquals(NombreEstadoBatalla.PERDIDA, perdida.getEstadoBatalla());
        assertEquals(50, sistema.exitoCampania());
    }

    private Batalla crearBatalla(SistemaBatallas sistema, String lugar) throws IngresoInvalidoException {
        return sistema.agregarBatalla(lugar, new CategoriaTactica("Secuencial"), 6, 6,
                Arrays.asList(new CategoriaBarco("Destructor", 1)),
                new DespliegueFijo(Arrays.asList(new UbicacionBarco(5, 5, Orientacion.HORIZONTAL))));
    }

    private Batalla crearBatallaEnCombate(SistemaBatallas sistema, String lugar, int fila, int columna)
            throws IngresoInvalidoException {
        Batalla batalla = crearBatalla(sistema, lugar);
        batalla.ubicarProximoBarcoHumano(fila, columna, Orientacion.HORIZONTAL);
        batalla.librarBatalla();
        return batalla;
    }
}
