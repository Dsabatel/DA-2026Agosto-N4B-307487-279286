package com.obligatorio.batallanaval.presentador;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BatallaSalaOperacionesDto;

import jakarta.servlet.http.HttpSession;

class PresentadorSalaOperacionesTest {

    private Fachada fachada;
    private ConexionNavegador conexionNavegador;
    private PresentadorSalaOperaciones presentador;

    @BeforeEach
    void preparar() {
        fachada = mock(Fachada.class);
        conexionNavegador = mock(ConexionNavegador.class);
        presentador = new PresentadorSalaOperaciones(fachada, conexionNavegador);
    }

    @Test
    void iniciarDevuelveResumenYBatallasDeLaSalaDeOperaciones() {
        Batalla batalla = mock(Batalla.class);
        when(fachada.contarBatallasEnEstado(NombreEstadoBatalla.GANADA)).thenReturn(2);
        when(fachada.contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA)).thenReturn(1);
        when(fachada.exitoCampania()).thenReturn(66);
        when(fachada.getBatallas()).thenReturn(new ArrayList<>(List.of(batalla)));
        when(batalla.getLugar()).thenReturn("Bahia del trueno");
        when(batalla.getAnchoOceano()).thenReturn(8);
        when(batalla.getAltoOceano()).thenReturn(6);
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.COMBATE);
        when(batalla.calcularTamanioTotalFlota()).thenReturn(10);
        when(batalla.calcularPartesSanasFlotaMaquina()).thenReturn(7);
        when(batalla.calcularPartesSanasFlotaHumana()).thenReturn(8);

        Commands respuesta = presentador.iniciar();

        List<?> batallas = (List<?>) parametro(respuesta, "batallas");
        BatallaSalaOperacionesDto batallaDto = (BatallaSalaOperacionesDto) batallas.get(0);
        assertAll(
                () -> assertEquals(8, respuesta.getCommands().size()),
                () -> assertEquals(2, parametro(respuesta, "totalBatallasGanadas")),
                () -> assertEquals(1, parametro(respuesta, "totalBatallasPerdidas")),
                () -> assertEquals(66, parametro(respuesta, "exitoDeLaCampaniaPorcentaje")),
                () -> assertEquals("Iniciar nueva batalla",
                        parametro(respuesta, "botonParaIniciarNuevaBatalla")),
                () -> assertEquals("Entrar >", parametro(respuesta, "botonParaAccederALaBatalla")),
                () -> assertEquals("Bahia del trueno", batallaDto.getLugarDelCombate()),
                () -> assertEquals(8, batallaDto.getAnchoOceano()),
                () -> assertEquals(6, batallaDto.getAltoOceano()),
                () -> assertEquals("En combate", batallaDto.getEtiquetaEstado()),
                () -> assertEquals("status--alerta", batallaDto.getClaseEstado()),
                () -> assertEquals(0, batallaDto.getPosicion()),
                () -> assertEquals(10, batallaDto.getTamanioTotalFlota()),
                () -> assertEquals(7, batallaDto.getPartesSanasMaquina()),
                () -> assertEquals(8, batallaDto.getPartesSanasHumano()));

        verify(fachada).contarBatallasEnEstado(NombreEstadoBatalla.GANADA);
        verify(fachada).contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA);
        verify(fachada).exitoCampania();
        verify(fachada, atLeastOnce()).getBatallas();
        verify(fachada).agregarObservador(presentador);
    }

    @Test
    void iniciarDevuelveListaVaciaCuandoLaFachadaNoTieneListaDeBatallas() {
        when(fachada.getBatallas()).thenReturn(null);

        Commands respuesta = presentador.iniciar();

        assertEquals(List.of(), parametro(respuesta, "batallas"));
    }

    @Test
    void iniciarDevuelveListaVaciaCuandoLaListaContieneUnaBatallaNula() {
        when(fachada.getBatallas()).thenReturn(Arrays.asList((Batalla) null));

        Commands respuesta = presentador.iniciar();

        assertEquals(List.of(), parametro(respuesta, "batallas"));
    }

    @Test
    void iniciarMuestraBatallasGanadasYPerdidasConSuEstadoYSuPosicion() {
        Batalla ganada = mock(Batalla.class);
        Batalla perdida = mock(Batalla.class);
        when(ganada.getLugar()).thenReturn("Bahia ganada");
        when(ganada.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.GANADA);
        when(perdida.getLugar()).thenReturn("Bahia perdida");
        when(perdida.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.PERDIDA);
        when(fachada.contarBatallasEnEstado(NombreEstadoBatalla.GANADA)).thenReturn(1);
        when(fachada.contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA)).thenReturn(3);
        when(fachada.getBatallas()).thenReturn(new ArrayList<>(List.of(ganada, perdida)));

        Commands respuesta = presentador.iniciar();

        List<?> batallas = (List<?>) parametro(respuesta, "batallas");
        BatallaSalaOperacionesDto ganadaDto = (BatallaSalaOperacionesDto) batallas.get(0);
        BatallaSalaOperacionesDto perdidaDto = (BatallaSalaOperacionesDto) batallas.get(1);
        assertAll(
                () -> assertEquals("Ganada", ganadaDto.getEtiquetaEstado()),
                () -> assertEquals("status--exito", ganadaDto.getClaseEstado()),
                () -> assertEquals(0, ganadaDto.getPosicion()),
                () -> assertEquals("Perdida", perdidaDto.getEtiquetaEstado()),
                () -> assertEquals("status--peligro", perdidaDto.getClaseEstado()),
                () -> assertEquals(1, perdidaDto.getPosicion()),
                () -> assertEquals("(1 de 4 batallas)", parametro(respuesta, "exitoDeLaCampaniaTexto")));
    }

    @Test
    void entrarGuardaLaBatallaEnLaSesionYRedirigeAStatusCorrecto() throws IngresoInvalidoException {
        Batalla batalla = mock(Batalla.class);
        HttpSession sesion = mock(HttpSession.class);
        when(fachada.getBatallaEnPosicion(2)).thenReturn(batalla);
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.PREPARACION);

        Commands respuesta = presentador.entrar(2, sesion);

        verify(sesion).setAttribute(PresentadorBase.BATALLA_EN_SESION, batalla);
        assertEquals(1, respuesta.getCommands().size());
    }

    @Test
    void actualizarEnviaElResumenCuandoCambiaLaListaDeBatallas() {
        presentador.actualizar(Fachada.Eventos.modificacionEnListaBatallasSistema, null);

        verify(conexionNavegador).enviarJSON(any(Commands.class));
    }

    @Test
    void actualizarIgnoraEventosQueNoSonDeLaListaDeBatallas() {
        presentador.actualizar("otroEvento", null);

        verifyNoInteractions(conexionNavegador);
    }

    @Test
    void finalizarQuitaLaSalaComoObservadorDeLaFachada() {
        presentador.finalizar();

        verify(fachada).quitarObservador(presentador);
    }

    private Object parametro(Commands commands, String id) {
        return commands.getCommands().stream()
                .filter(command -> command.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No se encontró el comando " + id))
                .getParametro();
    }
}
