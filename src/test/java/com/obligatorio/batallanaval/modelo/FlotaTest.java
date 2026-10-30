package com.obligatorio.batallanaval.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

class FlotaTest {

    @Test
    void rechazaCrearUnaFlotaSinBarcos() {
        assertThrows(IngresoInvalidoException.class, () -> new Flota(List.of()));
    }

    @Test
    void validaFlotaConBarcosDeDiferentesCategorias() throws IngresoInvalidoException {
        CategoriaBarco portaaviones = new CategoriaBarco("Portaaviones", 5);
        CategoriaBarco submarino = new CategoriaBarco("Submarino", 2);
        Flota flota = new Flota(List.of(portaaviones, submarino));

        flota.validar();

        assertEquals(2, flota.getBarcos().size());
        assertEquals(2, flota.getCategoriasDeFlota().size());
        assertEquals(1, flota.contarBarcosDeCategoria(portaaviones));
        assertEquals(1, flota.contarBarcosDeCategoria(submarino));
    }

    @Test
    void calculaElTamanioTotalDeTodosLosBarcos() throws IngresoInvalidoException {
        Flota flota = new Flota(List.of(
                new CategoriaBarco("Acorazado", 4),
                new CategoriaBarco("Submarino", 2),
                new CategoriaBarco("Destructor", 1)));

        assertEquals(7, flota.calcularTamanioTotalFlota());
    }

    @Test
    void permiteHastaSeisBarcosDeLaMismaCategoria() throws IngresoInvalidoException {
        CategoriaBarco destructor = new CategoriaBarco("Destructor", 1);
        Flota flota = new Flota(Arrays.asList(
                destructor, destructor, destructor, destructor, destructor, destructor));

        flota.validar();

        assertEquals(6, flota.contarBarcosDeCategoria(destructor));
    }

    @Test
    void rechazaMasDeSeisBarcosDeLaMismaCategoria() throws IngresoInvalidoException {
        CategoriaBarco destructor = new CategoriaBarco("Destructor", 1);
        Flota flota = new Flota(Arrays.asList(
                destructor, destructor, destructor, destructor, destructor, destructor, destructor));

        assertThrows(IngresoInvalidoException.class, flota::validar);
    }

    @Test
    void rechazaUnaCategoriaDeBarcoInvalida() throws IngresoInvalidoException {
        Flota flota = new Flota(List.of(new CategoriaBarco("Destructor", 0)));

        assertThrows(IngresoInvalidoException.class, flota::validar);
    }

    @Test
    void rechazaUnaCategoriaNull() throws IngresoInvalidoException {
        Flota flota = new Flota(Arrays.asList((CategoriaBarco) null));

        assertThrows(IngresoInvalidoException.class, flota::validar);
    }
}
