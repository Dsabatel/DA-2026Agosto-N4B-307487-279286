package com.obligatorio.batallanaval.presentador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.Celda;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.InicializarDto;
import com.obligatorio.batallanaval.presentador.dtos.ValorDto;

class PresentadorLibrarBatallaTest {

    private static final String LUGAR = "Bahia del trueno";

    private Fachada fachada;
    private Batalla batalla;
    private ConexionNavegador conexionNavegador;
    private PresentadorLibrarBatalla presentador;

    @BeforeEach
    void preparar() throws IngresoInvalidoException {
        fachada = mock(Fachada.class);
        batalla = mock(Batalla.class);
        conexionNavegador = mock(ConexionNavegador.class);
        presentador = new PresentadorLibrarBatalla(fachada, conexionNavegador);

        when(fachada.getBatalla(LUGAR)).thenReturn(batalla);
        when(batalla.getLugar()).thenReturn(LUGAR);
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.COMBATE);
        when(batalla.getAnchoOceano()).thenReturn(8);
        when(batalla.getAltoOceano()).thenReturn(6);
        when(batalla.ronda()).thenReturn(1);
        when(batalla.getBajasMaquina()).thenReturn(new ArrayList<>());
    }

    @Test
    void iniciarMuestraElTituloLaRondaElEstadoYElBotonDeVolver() throws IngresoInvalidoException {
        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals(LUGAR, parametro(respuesta, "titulo"));
        assertEquals(1, parametro(respuesta, "ronda"));
        assertEquals("En combate", parametro(respuesta, "estadoBatalla"));
        assertEquals("Volver a la sala de operaciones",
                parametro(respuesta, "botonParaVolverASalaDeOperaciones"));
    }

    @Test
    void iniciarConfiguraElTableroConLasDimensionesYLosEscuchadores() throws IngresoInvalidoException {
        Commands respuesta = presentador.iniciar(LUGAR);

        InicializarDto inicializar = (InicializarDto) parametro(respuesta, "inicializar");
        assertEquals(6, inicializar.getNumeroCeldasVerticales());
        assertEquals(8, inicializar.getNumeroCeldasHorizontales());
        assertEquals("/clickEnAguasHumano", inicializar.getEscuchadorOceanoPropio());
        assertEquals("/clickEnAguasMaquina", inicializar.getEscuchadorOceanoEnemigo());
    }

    @Test
    void iniciarRedirigeALaSalaSiLaBatallaNoExiste() throws IngresoInvalidoException {
        when(fachada.getBatalla("Inexistente")).thenReturn(null);

        Commands respuesta = presentador.iniciar("Inexistente");

        assertEquals("/index.html", parametro(respuesta, "redirigir"));
        assertEquals(1, respuesta.getCommands().size());
    }

    @Test
    void iniciarRedirigeADesplegarFlotaSiLaBatallaEstaEnPreparacion() throws IngresoInvalidoException {
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.PREPARACION);

        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("/desplegarFlota.html?lugar=Bahia+del+trueno", parametro(respuesta, "redirigir"));
        assertEquals(1, respuesta.getCommands().size());
    }

    @Test
    void iniciarMuestraLasBajasEnemigasEnElOrdenEnQueFueronHundidas() throws IngresoInvalidoException {
        when(batalla.getBajasMaquina()).thenReturn(List.of(5, 2));

        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("{5} {2}", parametro(respuesta, "bajasEnemigas"));
    }

    @Test
    void iniciarMuestraLosDisparosEnAguasPropiasComoAguaImpactoYBarcos() throws IngresoInvalidoException {
        when(batalla.getCeldasConImpactoAguaHumano()).thenReturn(celdas(new Celda(0, 0)));
        when(batalla.getCeldasConImpactoBarcoHumano()).thenReturn(celdas(new Celda(1, 2)));
        when(batalla.getCeldasConPartesSanasBarcoHumano()).thenReturn(celdas(new Celda(3, 4)));

        Commands respuesta = presentador.iniciar(LUGAR);

        List<ValorDto> propias = valoresDe(respuesta, PresentadorBase.AGUAS_PROPIAS);
        assertEquals(3, propias.size());
        assertValor(propias.get(0), 0, 0, "agua");
        assertValor(propias.get(1), 1, 2, "impacto");
        assertValor(propias.get(2), 3, 4, "barco");
    }

    @Test
    void iniciarMuestraLosDisparosEnAguasEnemigasComoAguaImpactoYBarcos() throws IngresoInvalidoException {
        when(batalla.getCeldasConImpactoAguaMaquina()).thenReturn(celdas(new Celda(0, 1)));
        when(batalla.getCeldasConImpactoBarcoMaquina()).thenReturn(celdas(new Celda(2, 3)));

        Commands respuesta = presentador.iniciar(LUGAR);

        List<ValorDto> enemigas = valoresDe(respuesta, PresentadorBase.AGUAS_ENEMIGAS);
        assertEquals(2, enemigas.size());
        assertValor(enemigas.get(0), 0, 1, "agua");
        assertValor(enemigas.get(1), 2, 3, "impacto");
    }

    @Test
    void iniciarNoRevelaBarcosEnemigosMientrasLaBatallaEstaEnCombate() throws IngresoInvalidoException {
        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals(0, valoresDe(respuesta, PresentadorBase.AGUAS_ENEMIGAS).size());
    }

    @Test
    void batallaPerdidaMuestraEstadoPerdidaYRevelaLosBarcosEnemigos() throws IngresoInvalidoException {
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.PERDIDA);
        when(batalla.getCeldasMaquinaReveladas()).thenReturn(celdas(new Celda(4, 5)));

        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("Perdida", parametro(respuesta, "estadoBatalla"));
        List<ValorDto> enemigas = valoresDe(respuesta, PresentadorBase.AGUAS_ENEMIGAS);
        assertEquals(1, enemigas.size());
        assertValor(enemigas.get(0), 4, 5, "barco");
    }

    @Test
    void batallaGanadaMuestraEstadoGanada() throws IngresoInvalidoException {
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.GANADA);
        when(batalla.getBajasMaquina()).thenReturn(List.of(4, 3, 1));

        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("Ganada", parametro(respuesta, "estadoBatalla"));
        assertEquals("{4} {3} {1}", parametro(respuesta, "bajasEnemigas"));
    }

    @Test
    void disparoDelegaLaRondaEnElModeloYDevuelveElEstadoActualizado() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        when(batalla.ronda()).thenReturn(2);
        when(batalla.getCeldasConImpactoAguaMaquina()).thenReturn(celdas(new Celda(2, 3)));

        presentador.disparar(2, 3);
        Commands respuesta = notificarCambioEnRondas();

        verify(batalla).gestionarRonda(2, 3);
        assertEquals(2, parametro(respuesta, "ronda"));
        assertEquals("En combate", parametro(respuesta, "estadoBatalla"));
        List<ValorDto> enemigas = valoresDe(respuesta, PresentadorBase.AGUAS_ENEMIGAS);
        assertEquals(1, enemigas.size());
        assertValor(enemigas.get(0), 2, 3, "agua");
    }

    @Test
    void disparoQueHundeLaUltimaParteDeLaFlotaEnemigaTerminaLaBatallaGanada()
            throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.GANADA);
        when(batalla.getBajasMaquina()).thenReturn(List.of(2));

        presentador.disparar(1, 1);
        Commands respuesta = notificarCambioEnRondas();

        assertEquals("Ganada", parametro(respuesta, "estadoBatalla"));
        assertEquals("{2}", parametro(respuesta, "bajasEnemigas"));
    }

    @Test
    void disparoQueHundeLaFlotaPropiaTerminaLaBatallaPerdida() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.PERDIDA);
        when(batalla.getCeldasMaquinaReveladas()).thenReturn(celdas(new Celda(0, 7)));

        presentador.disparar(1, 1);
        Commands respuesta = notificarCambioEnRondas();

        assertEquals("Perdida", parametro(respuesta, "estadoBatalla"));
        assertEquals(1, valoresDe(respuesta, PresentadorBase.AGUAS_ENEMIGAS).size());
    }

    @Test
    void disparoSobreUnaCeldaYaDisparadaPropagaElError() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        doThrow(new IngresoInvalidoException("No se puede disparar dos veces a la misma celda"))
                .when(batalla).gestionarRonda(1, 1);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.disparar(1, 1));

        assertEquals("No se puede disparar dos veces a la misma celda", exception.getMessage());
    }

    @Test
    void disparoFueraDelOceanoPropagaElError() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        doThrow(new IngresoInvalidoException("La celda está fuera del océano"))
                .when(batalla).gestionarRonda(-1, 2);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.disparar(-1, 2));

        assertEquals("La celda está fuera del océano", exception.getMessage());
    }

    @Test
    void clickEnAguasPropiasRechazaElDisparo() {
        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.clickEnAguasHumano());

        assertEquals("No puede disparar en aguas propias", exception.getMessage());
    }

    @Test
    void disparoSinBatallaCargadaInformaElError() {
        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.disparar(1, 1));

        assertEquals("No se puede disparar", exception.getMessage());
    }

    @Test
    void finalizarQuitaElObservadorDeLaBatalla() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        presentador.finalizar();

        verify(batalla).quitarObservador(presentador);
    }

    @Test
    void iniciarOtraVezQuitaElObservadorDeLaBatallaAnterior() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        presentador.iniciar(LUGAR);

        verify(batalla).quitarObservador(presentador);
    }

    @Test
    void actualizarIgnoraEventosQueNoSonDeLaBatalla() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        presentador.actualizar("otroEvento", batalla);

        verifyNoInteractions(conexionNavegador);
    }

    @Test
    void sinBajasEnemigasNoSeEnviaElComandoDeBajas() throws IngresoInvalidoException {
        Commands respuesta = presentador.iniciar(LUGAR);

        assertTrue(respuesta.getCommands().stream()
                .noneMatch(command -> command.getId().equals("bajasEnemigas")));
    }

    @Test
    void celdasNulasEnElOceanoInformanErrorAlPoblarElTablero() {
        when(batalla.getCeldasConImpactoAguaHumano()).thenReturn(null);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.iniciar(LUGAR));

        assertEquals("Error al poblar los oceanos", exception.getMessage());
    }

    private Object parametro(Commands commands, String id) {
        return commands.getCommands().stream()
                .filter(command -> command.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No se encontró el comando " + id))
                .getParametro();
    }

    private Commands notificarCambioEnRondas() throws IngresoInvalidoException {
        presentador.actualizar(Batalla.Eventos.modificacionEnBatalla, batalla);
        ArgumentCaptor<Commands> captor = ArgumentCaptor.forClass(Commands.class);
        verify(conexionNavegador).enviarJSON(captor.capture());
        return captor.getValue();
    }

    private List<Celda> celdas(Celda... celdas) {
        return new ArrayList<>(List.of(celdas));
    }

    private List<ValorDto> valoresDe(Commands commands, String id) {
        List<ValorDto> valores = new ArrayList<>();
        for (Command command : commands.getCommands()) {
            if (command.getId().equals(id)) {
                valores.add((ValorDto) command.getParametro());
            }
        }
        return valores;
    }

    private void assertValor(ValorDto valor, int vertical, int horizontal, String icono) {
        assertEquals(vertical, valor.getCoordenadaVertical());
        assertEquals(horizontal, valor.getCoordenadaHorizontal());
        assertEquals(icono, valor.getValor());
    }
}
