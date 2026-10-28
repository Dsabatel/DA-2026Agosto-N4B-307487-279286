package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.Celda;
import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.TextoDto;
import com.obligatorio.batallanaval.presentador.dtos.ValorDto;
import com.obligatorio.batallanaval.presentador.dtos.InicializarDto;

@RestController
@SessionScope
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {

    private final int POSICION_PREDETERMINADA = 0;
    private final String ENDPOINT_ESCUCHADOR_AGUAS_HUMANO = "/ubicarBarco";
    private final String ENDPOINT_ESCUCHADOR_AGUAS_MAQUINA = "/clickEnAguasMaquina";
    private static final String URL_SALA_OPERACIONES = "/salaDeOperaciones.html";
    private static final String URL_LIBRAR_BATALLA = "/librarBatalla.html";
    private Fachada fachada;
    private Batalla batalla;

    public PresentadorDesplegarFlota(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(@RequestParam String lugar,
            @RequestParam(defaultValue = "HORIZONTAL") Orientacion orientacion)
            throws IngresoInvalidoException {
        batalla = fachada.getBatalla(lugar);
        if (batalla == null) {
            return Commands.create(redirigir(URL_SALA_OPERACIONES));
        }
        Commands respuesta = comandosIniciales(orientacion);
        agregarCeldasConBarcos(respuesta);
        return respuesta;
    }

    @PostMapping("/cambiarOrientacion")
    public Commands cambiarOrientacion(@RequestParam Orientacion orientacion)
            throws IngresoInvalidoException {
        return Commands.create(leyendaDeAccion(orientacion));
    }

    @PostMapping("/ubicarBarco")
    public Commands ubicarBarco(@RequestParam int y, @RequestParam int x,
            @RequestParam Orientacion orientacion)
            throws IngresoInvalidoException {
        batalla.ubicarProximoBarcoHumano(y, x, orientacion);
        Commands respuesta = Commands.create();
        agregarCeldasConBarcos(respuesta);
        respuesta.add(barcosDisponibles());
        respuesta.add(leyendaDeAccion(orientacion));
        return respuesta;
    }

    @PostMapping("/clickEnAguasMaquina")
    public void clickEnAguasMaquina()
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("No puede ubicar barcos en aguas enemigas");
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws IngresoInvalidoException {
        batalla.librarBatalla();
        return Commands.create(redirigir(URL_LIBRAR_BATALLA));
    }

    // ============================== Command ================================

    private Command botonParaVolverASalaDeOperaciones() {
        return new Command("botonParaVolverASalaDeOperaciones", "Volver a la sala de operaciones");
    }

    private Command botonParaIniciarLaBatalla() {
        return new Command("botonParaIniciarLaBatalla", "Librar batalla");
    }

    private Command inicializarTablero() throws IngresoInvalidoException {
        return new Command("inicializar",
                new InicializarDto(batalla.getAltoOceano(), batalla.getAnchoOceano(), ENDPOINT_ESCUCHADOR_AGUAS_HUMANO,
                        ENDPOINT_ESCUCHADOR_AGUAS_MAQUINA));
    }

    private Command leyendaDeAccion(Orientacion orientacion) throws IngresoInvalidoException {
        Barco barco = batalla.getProximoBarcoParaDesplegar();
        String texto = barco == null
                ? "Batalla preparada"
                : "Posicione su " + barco.getNombreCategoria()
                        + " en forma " + orientacion.name();

        return new Command("leyendaDeAccion", texto);
    }

    private Command barcoSeleccionado(int pos) {
        return new Command("barcoSeleccionado", pos);
    }

    private Command orientacion(Orientacion orientacion) {
        return new Command("orientacion", orientacion.name());
    }

    private Command redirigir(String urlDestino) {
        return new Command("redirigir", urlDestino);
    }

    private Command titulo() {
        return new Command("titulo", "Desplegando la Flota");
    }

    private Command lugarDeCombate() {
        return new Command("lugarDeCombate", batalla.getLugar());
    }

    private Command barcosDisponibles() throws IngresoInvalidoException {
        ArrayList<TextoDto> lista = new ArrayList<>();
        List<Barco> barcos = batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc();
        if (barcos == null || barcos.contains(null)) {
            return new Command("barcosDisponibles", new ArrayList<>());
        }
        for (Barco barco : barcos) {
            lista.add(new TextoDto(barco.getNombreCategoria()));
        }
        return new Command("barcosDisponibles", lista);
    }

    // --------------------- Métodos accesorios Command ------------------------

    private void agregarCeldasConBarcos(Commands comandos)
            throws IngresoInvalidoException {
        List<Celda> celdasOcupadas = batalla.getCeldasConBarcosHumanos();
        for (Celda celda : celdasOcupadas) {
            ValorDto valor = new ValorDto(
                    celda.getX(),
                    celda.getY(),
                    "barco");
            comandos.add(new Command("mostrarAguasPropias", valor));
        }
    }

    private Commands comandosIniciales(Orientacion orientacion)
            throws IngresoInvalidoException {
        return Commands.create(
                titulo(),
                lugarDeCombate(),
                barcosDisponibles(),
                orientacion(orientacion),
                barcoSeleccionado(POSICION_PREDETERMINADA),
                leyendaDeAccion(orientacion),
                inicializarTablero(),
                botonParaIniciarLaBatalla(),
                botonParaVolverASalaDeOperaciones());
    }
}
