package com.obligatorio.batallanaval.presentador;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.DespliegueAleatorio;
import com.obligatorio.batallanaval.modelo.Flota;
import com.obligatorio.batallanaval.modelo.Oceano;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BarcoCantidadesDto;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaBarcoDto;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaTacticaDto;
import com.obligatorio.batallanaval.presentador.dtos.NuevaBatallaDto;

import jakarta.servlet.http.HttpSession;

class PresentadorNuevaBatallaTest {

    private static final String LUGAR = "Bahia del trueno";

    private Fachada fachada;
    private HttpSession sesion;
    private PresentadorNuevaBatalla presentador;

    @BeforeEach
    void preparar() {
        fachada = mock(Fachada.class);
        sesion = mock(HttpSession.class);
        presentador = new PresentadorNuevaBatalla(fachada);
    }

    @Test
    void iniciarDevuelveCatalogosYConfiguracionDeValidaciones() throws IngresoInvalidoException {
        List<CategoriaTactica> tacticas = new ArrayList<>(
                List.of(new CategoriaTactica("Secuencial")));
        List<CategoriaBarco> categorias = new ArrayList<>(
                List.of(new CategoriaBarco("Destructor", 1)));
        when(fachada.getCategoriasTactica()).thenReturn(tacticas);
        when(fachada.getCategoriasBarco()).thenReturn(categorias);

        Commands respuesta = presentador.iniciar();

        List<?> tacticasDevueltas = (List<?>) parametro(respuesta, "categoriasTactica");
        List<?> categoriasDevueltas = (List<?>) parametro(respuesta, "categoriasBarco");

        assertAll(
                () -> assertEquals("Preparar una nueva batalla", parametro(respuesta, "titulo")),
                () -> assertEquals("Continuar", parametro(respuesta, "botonParaContinuarADesplegar")),
                () -> assertEquals("Secuencial",
                        ((CategoriaTacticaDto) tacticasDevueltas.get(0)).getNombre()),
                () -> assertEquals("Destructor",
                        ((CategoriaBarcoDto) categoriasDevueltas.get(0)).getNombre()),
                () -> assertEquals(Oceano.MINIMO_CELDAS, parametro(respuesta, "minimoDeCeldas")),
                () -> assertEquals(Oceano.MAXIMO_CELDAS, parametro(respuesta, "maximoDeCeldas")),
                () -> assertEquals(Flota.MINIMA_CANTIDAD_BARCOS_POR_CATEGORIA,
                        parametro(respuesta, "minimoDeBarcosPorCategoria")),
                () -> assertEquals(Flota.MAXIMA_CANTIDAD_BARCOS_POR_CATEGORIA,
                        parametro(respuesta, "maximoDeBarcosPorCategoria")));
    }

    @Test
    void iniciarAceptaLosCatalogosInmutablesDevueltosPorLaFachada()
            throws IngresoInvalidoException {
        when(fachada.getCategoriasTactica())
                .thenReturn(List.of(new CategoriaTactica("Secuencial")));
        when(fachada.getCategoriasBarco())
                .thenReturn(List.of(new CategoriaBarco("Destructor", 1)));

        assertDoesNotThrow(() -> presentador.iniciar());
    }

    @Test
    void desplegarFlotaEnlazaLosCamposIndexadosYAgregaLaBatalla() throws Exception {
        CategoriaTactica tactica = new CategoriaTactica("Secuencial");
        CategoriaBarco destructor = new CategoriaBarco("Destructor", 1);
        Batalla batalla = mock(Batalla.class);
        when(fachada.getCategoriasTactica()).thenReturn(List.of(tactica));
        when(fachada.getCategoriasBarcoPorCantidad(anyMap())).thenReturn(List.of(destructor));
        when(fachada.agregarBatalla(eq(LUGAR), eq(tactica), eq(8), eq(8), eq(List.of(destructor)),
                any(DespliegueAleatorio.class))).thenReturn(batalla);
        when(batalla.getLugar()).thenReturn(LUGAR);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(presentador).build();

        String respuesta = mockMvc.perform(
                MockMvcRequestBuilders.post("/nuevaBatalla/desplegarFlota")
                        .param("lugar", LUGAR)
                        .param("tactica", "0")
                        .param("columnas", "8")
                        .param("filas", "8")
                        .param("listaCantidades[0].nombre", "Destructor")
                        .param("listaCantidades[0].cantidad", "1")
                        .param("listaCantidades[1].nombre", "Destructor")
                        .param("listaCantidades[1].cantidad", "2"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        verify(fachada).getCategoriasBarcoPorCantidad(Map.of("Destructor", 3));
        verify(fachada).agregarBatalla(eq(LUGAR), eq(tactica), eq(8), eq(8), eq(List.of(destructor)),
                any(DespliegueAleatorio.class));
        assertTrue(respuesta.contains("redirigir"));
        assertTrue(respuesta.contains("/desplegarFlota.html"));
    }

    @Test
    void desplegarFlotaGuardaLaNuevaBatallaEnLaSesion() throws IngresoInvalidoException {
        Batalla batalla = mock(Batalla.class);
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));
        when(fachada.agregarBatalla(any(), any(), anyInt(), anyInt(), any(), any())).thenReturn(batalla);

        Commands respuesta = presentador.desplegarFlota(datosNuevaBatalla(0), sesion);

        verify(sesion).setAttribute(PresentadorBase.BATALLA_EN_SESION, batalla);
        assertEquals("/desplegarFlota.html", parametro(respuesta, "redirigir"));
    }

    @Test
    void desplegarFlotaRechazaUnIndiceDeTacticaNegativo() throws IngresoInvalidoException {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));

        IngresoInvalidoException exception = assertThrows(
                IngresoInvalidoException.class,
                () -> presentador.desplegarFlota(datosNuevaBatalla(-1), sesion));

        assertEquals("Táctica inválida", exception.getMessage());
        verify(fachada).getCategoriasTactica();
        verifyNoMoreInteractions(fachada);
    }

    @Test
    void desplegarFlotaRechazaUnIndiceDeTacticaFueraDeRango() throws IngresoInvalidoException {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));

        IngresoInvalidoException exception = assertThrows(
                IngresoInvalidoException.class,
                () -> presentador.desplegarFlota(datosNuevaBatalla(1), sesion));

        assertEquals("Táctica inválida", exception.getMessage());
        verify(fachada).getCategoriasTactica();
        verifyNoMoreInteractions(fachada);
    }

    @Test
    void desplegarFlotaInformaSiNoSeIndicanLasCeldasHorizontales() {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));
        NuevaBatallaDto datos = datosNuevaBatalla(0);
        datos.setColumnas(null);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.desplegarFlota(datos, sesion));

        assertEquals("Debe indicar la cantidad de celdas horizontales", exception.getMessage());
    }

    @Test
    void desplegarFlotaInformaSiNoSeIndicanLasCeldasVerticales() {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));
        NuevaBatallaDto datos = datosNuevaBatalla(0);
        datos.setFilas(null);

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.desplegarFlota(datos, sesion));

        assertEquals("Debe indicar la cantidad de celdas verticales", exception.getMessage());
    }

    @Test
    void desplegarFlotaPropagaLosErroresDeValidacionDeLaFachada() throws IngresoInvalidoException {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));
        when(fachada.agregarBatalla(any(), any(), anyInt(), anyInt(), any(), any()))
                .thenThrow(new IngresoInvalidoException(
                        "No se puede librar más de una batalla en el mismo lugar, cambie de nombre"));

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.desplegarFlota(datosNuevaBatalla(0), sesion));

        assertEquals("No se puede librar más de una batalla en el mismo lugar, cambie de nombre",
                exception.getMessage());
    }

    @Test
    void desplegarFlotaInformaSiLaFachadaNoCreaLaBatalla() {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));

        IngresoInvalidoException exception = assertThrows(IngresoInvalidoException.class,
                () -> presentador.desplegarFlota(datosNuevaBatalla(0), sesion));

        assertEquals("No se pudo crear la batalla", exception.getMessage());
    }

    @Test
    void desplegarFlotaIgnoraLasCantidadesConUnElementoNulo() throws IngresoInvalidoException {
        when(fachada.getCategoriasTactica()).thenReturn(List.of(new CategoriaTactica("Secuencial")));
        List<BarcoCantidadesDto> cantidades = new ArrayList<>();
        cantidades.add(null);
        NuevaBatallaDto datos = datosNuevaBatalla(0);
        datos.setListaCantidades(cantidades);

        assertThrows(IngresoInvalidoException.class, () -> presentador.desplegarFlota(datos, sesion));

        verify(fachada).getCategoriasBarcoPorCantidad(Map.<String, Integer>of());
    }

    private NuevaBatallaDto datosNuevaBatalla(int tactica) {
        NuevaBatallaDto datos = new NuevaBatallaDto();
        datos.setLugar(LUGAR);
        datos.setTactica(tactica);
        datos.setColumnas(8);
        datos.setFilas(8);
        datos.setListaCantidades(List.of(new BarcoCantidadesDto("Destructor", 1)));
        return datos;
    }

    private Object parametro(Commands commands, String id) {
        return commands.getCommands().stream()
                .filter(command -> command.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No se encontró el comando " + id))
                .getParametro();
    }
}
