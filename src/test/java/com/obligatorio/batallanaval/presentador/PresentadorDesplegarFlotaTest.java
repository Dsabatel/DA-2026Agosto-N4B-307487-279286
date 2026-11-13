package com.obligatorio.batallanaval.presentador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.atLeastOnce;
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

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.Celda;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaBarcoDto;
import com.obligatorio.batallanaval.presentador.dtos.InicializarDto;
import com.obligatorio.batallanaval.presentador.dtos.ValorDto;

class PresentadorDesplegarFlotaTest {

    private static final String LUGAR = "Bahia del trueno";

    private Fachada fachada;
    private Batalla batalla;
    private ConexionNavegador conexionNavegador;
    private PresentadorDesplegarFlota presentador;

    @BeforeEach
    void preparar() throws IngresoInvalidoException {
        fachada = mock(Fachada.class);
        batalla = mock(Batalla.class);
        conexionNavegador = mock(ConexionNavegador.class);
        presentador = new PresentadorDesplegarFlota(fachada, conexionNavegador, new ProveedorOrientaciones());

        when(fachada.getBatalla(LUGAR)).thenReturn(batalla);
        when(batalla.getLugar()).thenReturn(LUGAR);
        when(batalla.getAnchoOceano()).thenReturn(8);
        when(batalla.getAltoOceano()).thenReturn(6);
        when(batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc())
                .thenReturn(barcosDisponibles());
        when(batalla.getProximoBarcoParaDesplegar()).thenReturn(crearBarco("Portaaviones", 5));
        when(batalla.getCeldasConBarcosHumanos()).thenReturn(new ArrayList<>());
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.PREPARACION);
    }

    @Test
    void iniciarDevuelveLosComandosParaDesplegarLaFlota() throws IngresoInvalidoException {
        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("Desplegando la Flota", parametro(respuesta, "titulo"));
        assertEquals(LUGAR, parametro(respuesta, "lugarDeCombate"));
        assertEquals("HORIZONTAL", parametro(respuesta, "orientacion"));
        assertEquals(0, parametro(respuesta, "barcoSeleccionado"));
        assertEquals("Posicione su Portaaviones en forma HORIZONTAL",
                parametro(respuesta, "leyendaDeAccion"));

        List<?> barcos = (List<?>) parametro(respuesta, "barcosDisponibles");
        assertEquals(2, barcos.size());
        assertEquals("Portaaviones", ((CategoriaBarcoDto) barcos.get(0)).getNombre());
        assertEquals("Destructor", ((CategoriaBarcoDto) barcos.get(1)).getNombre());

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
    void iniciarRedirigeALibrarBatallaSiLaBatallaYaNoEstaEnPreparacion() throws IngresoInvalidoException {
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.COMBATE);

        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("/librarBatalla.html?lugar=Bahia+del+trueno", parametro(respuesta, "redirigir"));
        assertEquals(1, respuesta.getCommands().size());
    }

    @Test
    void cambiarOrientacionActualizaLaLeyenda() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        Commands respuesta = presentador.cambiarOrientacion(Orientacion.VERTICAL);

        assertEquals("Posicione su Portaaviones en forma VERTICAL",
                parametro(respuesta, "leyendaDeAccion"));
    }

    @Test
    void laOrientacionInicialesHorizontalYLaLeyendaMuestraElPrimerBarco() throws IngresoInvalidoException {
        Commands respuesta = presentador.iniciar(LUGAR);

        assertEquals("HORIZONTAL", parametro(respuesta, "orientacion"));
        assertEquals("Posicione su Portaaviones en forma HORIZONTAL",
                parametro(respuesta, "leyendaDeAccion"));
    }

    @Test
    void laLeyendaMuestraBatallaPrepadadaCuandoTodosLosBarcosEstanUbicados() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        List<Celda> celdasOcupadas = new ArrayList<>(List.of(new Celda(1, 2)));
        when(batalla.getCeldasConBarcosHumanos()).thenReturn(celdasOcupadas);
        when(batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc())
                .thenReturn(new ArrayList<>());
        when(batalla.getProximoBarcoParaDesplegar()).thenReturn(null);
        when(batalla.ubicarProximoBarcoHumano(1, 2, Orientacion.HORIZONTAL))
                .thenReturn(crearBarco("Portaaviones", 5));

        presentador.ubicarBarco(1, 2, Orientacion.HORIZONTAL);
        Commands respuesta = notificarCambioEnFlota();

        assertEquals("Batalla preparada", parametro(respuesta, "leyendaDeAccion"));
    }

    @Test
    void ubicarBarcoDelegaLaUbicacionYActualizaLosComandos()
            throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        List<Celda> celdasOcupadas = new ArrayList<>(List.of(new Celda(1, 2)));
        when(batalla.getCeldasConBarcosHumanos()).thenReturn(celdasOcupadas);
        when(batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc())
                .thenReturn(new ArrayList<>());
        when(batalla.getProximoBarcoParaDesplegar()).thenReturn(null);
        when(batalla.ubicarProximoBarcoHumano(1, 2, Orientacion.HORIZONTAL))
                .thenReturn(crearBarco("Portaaviones", 5));

        presentador.ubicarBarco(1, 2, Orientacion.HORIZONTAL);
        Commands respuesta = notificarCambioEnFlota();

        verify(batalla).ubicarProximoBarcoHumano(1, 2, Orientacion.HORIZONTAL);
        assertEquals("Batalla preparada", parametro(respuesta, "leyendaDeAccion"));
        assertEquals(0, ((List<?>) parametro(respuesta, "barcosDisponibles")).size());
        ValorDto celdaMostrada = (ValorDto) parametro(respuesta, "mostrarAguasPropias");
        assertEquals(1, celdaMostrada.getCoordenadaVertical());
        assertEquals(2, celdaMostrada.getCoordenadaHorizontal());
        assertEquals("barco", celdaMostrada.getValor());
    }

    @Test
    void propagaElErrorSiLaUbicacionDelBarcoNoEsValida() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        doThrow(new IngresoInvalidoException("El barco no puede ubicarse fuera del océano"))
                .when(batalla).ubicarProximoBarcoHumano(-1, 2, Orientacion.HORIZONTAL);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.ubicarBarco(-1, 2, Orientacion.HORIZONTAL));

        assertEquals("El barco no puede ubicarse fuera del océano", exception.getMessage());
    }

    @Test
    void rechazaElClickEnAguasEnemigas() {
        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.clickEnAguasMaquina());

        assertEquals("No puede ubicar barcos en aguas enemigas", exception.getMessage());
    }

    @Test
    void librarBatallaDelegaEnElModeloYRedirige() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        Commands respuesta = presentador.librarBatalla();

        verify(batalla).librarBatalla();
        assertEquals("/librarBatalla.html?lugar=Bahia+del+trueno", parametro(respuesta, "redirigir"));
    }

    @Test
    void propagaElErrorAlIntentarLibrarBatallaAntesDeUbicarTodaLaFlota()
            throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        doThrow(new IngresoInvalidoException("Debe posicionar todos sus barcos primero"))
                .when(batalla).librarBatalla();

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.librarBatalla());

        assertEquals("Debe posicionar todos sus barcos primero", exception.getMessage());
    }

    @Test
    void ubicarBarcoInformaSiLaBatallaNoPudoUbicarloSinPropagarUnaFlotaInvalida() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        when(batalla.ubicarProximoBarcoHumano(3, 4, Orientacion.VERTICAL)).thenReturn(null);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.ubicarBarco(3, 4, Orientacion.VERTICAL));

        assertEquals("No se pudo ubicar el barco", exception.getMessage());
    }

    @Test
    void cambioDeOrientacionNotificadoRefrescaLaOrientacionEnLaVista() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        presentador.cambiarOrientacion(Orientacion.VERTICAL);

        presentador.actualizar(OrientacionDespliegue.Eventos.cambioOrientacion, batalla);

        ArgumentCaptor<Commands> captor = ArgumentCaptor.forClass(Commands.class);
        verify(conexionNavegador, atLeastOnce()).enviarJSON(captor.capture());
        assertEquals("VERTICAL", parametro(captor.getValue(), "orientacion"));
    }

    @Test
    void actualizarSaleDeLaBatallaYNoEnviaNadaSiYaNoEstaEnPreparacion() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);
        when(batalla.getEstadoBatalla()).thenReturn(NombreEstadoBatalla.COMBATE);

        presentador.actualizar(Batalla.Eventos.modificacionEnBatalla, batalla);

        verify(batalla).quitarObservador(presentador);
        verifyNoInteractions(conexionNavegador);
    }

    @Test
    void actualizarIgnoraEventosQueNoSonDeLaFlota() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        presentador.actualizar("otroEvento", batalla);

        verifyNoInteractions(conexionNavegador);
    }

    @Test
    void finalizarQuitaElObservadorDeLaBatalla() throws IngresoInvalidoException {
        presentador.iniciar(LUGAR);

        presentador.finalizar();

        verify(batalla).quitarObservador(presentador);
    }

    private Object parametro(Commands commands, String id) {
        return commands.getCommands().stream()
                .filter(command -> command.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No se encontró el comando " + id))
                .getParametro();
    }

    private Commands notificarCambioEnFlota() throws IngresoInvalidoException {
        presentador.actualizar(Batalla.Eventos.modificacionEnBatalla, batalla);
        ArgumentCaptor<Commands> captor = ArgumentCaptor.forClass(Commands.class);
        verify(conexionNavegador).enviarJSON(captor.capture());
        return captor.getValue();
    }

    private List<Barco> barcosDisponibles() {
        List<Barco> barcos = new ArrayList<>();
        barcos.add(crearBarco("Portaaviones", 5));
        barcos.add(crearBarco("Destructor", 1));
        return barcos;
    }

    private Barco crearBarco(String nombre, int tamanio) {
        return new Barco(new CategoriaBarco(nombre, tamanio));
    }
}
