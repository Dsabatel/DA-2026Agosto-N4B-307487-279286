package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.Celda;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.TextoDto;
import com.obligatorio.batallanaval.presentador.dtos.ValorDto;
import com.obligatorio.batallanaval.presentador.dtos.InicializarDto;
import com.obligatorio.batallanaval.utilidad.Utilidad;

@RestController
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {

    private final int POSICION_PREDETERMINADA = 0;
    private final String ENDPOINT_ESCUCHADOR_AGUAS_PROPIAS = "/clickEnAguasPropias";
    private final String ENDPOINT_ESCUCHADOR_AGUAS_ENEMIGAS = "/clickEnAguasEnemigas";

    private static final String HORIZONTAL = "Horizontal";
    private static final String VERTICAL = "Vertical";
    private static final String URL_SALA_OPERACIONES = "/salaDeOperaciones.html";
    private Fachada fachada;

    public PresentadorDesplegarFlota(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(@RequestParam String lugar, @RequestParam(defaultValue = HORIZONTAL) String orientacion)
            throws IngresoInvalidoException {
        Batalla batalla = buscarBatalla(lugar);
        validarOrientacion(orientacion);
        if (Utilidad.contieneNulosOVacios(batalla)) {
            return Commands.create(volverAPresentadorSalaOperaciones(URL_SALA_OPERACIONES));
        }
        Commands respuesta = comandosIniciales(batalla, orientacion);
        agregarCeldasConBarcos(respuesta, batalla);

        return respuesta;
    }

    @PostMapping("/cambiarOrientacion")
    public Commands cambiarOrientacion(
            @RequestParam String lugar,
            @RequestParam String orientacion)
            throws IngresoInvalidoException {
        Batalla batalla = buscarBatalla(lugar);
        validarOrientacion(orientacion);
        return Commands.create(leyendaDeAccion(batalla, orientacion));
    }

    @PostMapping("/clickEnAguasPropias")
    public Commands ubicarBarco(@RequestParam int coordenadaVertical, @RequestParam int coordenadaHorizontal,
            @RequestParam String lugar,
            @RequestParam String orientacion)
            throws IngresoInvalidoException {
        Batalla batalla = buscarBatalla(lugar);
        validarOrientacion(orientacion);
        batalla.ubicarProximoBarcoHumano(
                coordenadaVertical,
                coordenadaHorizontal,
                orientacion);
        Commands respuesta = Commands.create();
        agregarCeldasConBarcos(respuesta, batalla);
        respuesta.add(barcosDisponibles(batalla));
        respuesta.add(leyendaDeAccion(batalla, orientacion));
        return respuesta;
    }

    @PostMapping("/clickEnAguasEnemigas")
    public void clickEnAguasEnemigas(@RequestParam int coordenadaVertical, @RequestParam int coordenadaHorizontal)
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("No puede ubicar barcos en aguas enemigas");
    }

    // ============================== Command ================================

    private Command inicializarTablero(Batalla batalla) throws IngresoInvalidoException {
        return new Command("inicializar",
                new InicializarDto(batalla.getAltoOceano(), batalla.getAnchoOceano(), ENDPOINT_ESCUCHADOR_AGUAS_PROPIAS,
                        ENDPOINT_ESCUCHADOR_AGUAS_ENEMIGAS));
    }

    private Command leyendaDeAccion(Batalla batalla, String orientacion) throws IngresoInvalidoException {
        Barco barco = batalla.getProximoBarcoParaDesplegar();
        String texto = barco == null
                ? "Batalla preparada"
                : "Posicione su " + barco.getNombreCategoria()
                        + " en forma " + orientacion;

        return new Command("leyendaDeAccion", texto);
    }

    private Command barcoSeleccionado(int pos) {
        return new Command("barcoSeleccionado", pos);
    }

    private Command orientacion(String orientacion) {
        return new Command("orientacion", orientacion);
    }

    private Command volverAPresentadorSalaOperaciones(String urlDestino) {
        return new Command("volverAPresentadorSalaOperaciones", urlDestino);
    }

    private Command titulo() {
        return new Command("titulo", "Desplegando la Flota");
    }

    private Command lugarDeCombate(Batalla batalla) {
        return new Command("lugarDeCombate", batalla.getLugar());
    }

    private Command barcosDisponibles(Batalla batalla) throws IngresoInvalidoException {
        ArrayList<TextoDto> lista = new ArrayList<>();
        List<Barco> barcos = batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc();
        if (Utilidad.contieneNulosOVacios(barcos)) {
            return new Command("barcosDisponibles", new ArrayList<>());
        }
        for (Barco barco : barcos) {
            lista.add(new TextoDto(barco.getNombreCategoria()));
        }
        return new Command("barcosDisponibles", lista);
    }

    // --------------------- Métodos accesorios Command ------------------------

    private void agregarCeldasConBarcos(Commands comandos, Batalla batalla)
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

    private Commands comandosIniciales(Batalla batalla, String orientacion)
            throws IngresoInvalidoException {
        return Commands.create(
                titulo(),
                lugarDeCombate(batalla),
                barcosDisponibles(batalla),
                orientacion(orientacion),
                barcoSeleccionado(POSICION_PREDETERMINADA),
                leyendaDeAccion(batalla, orientacion),
                inicializarTablero(batalla));
    }

    // ========================= Métodos accesorios ========================

    private Batalla buscarBatalla(String lugar)
            throws IngresoInvalidoException {
        Batalla batalla = fachada.getBatalla(lugar);
        if (batalla == null) {
            throw new IngresoInvalidoException("La batalla no existe");
        }
        return batalla;
    }

    private void validarOrientacion(String orientacion)
            throws IngresoInvalidoException {
        if (!HORIZONTAL.equals(orientacion) && !VERTICAL.equals(orientacion)) {
            throw new IngresoInvalidoException("La orientación no es válida");
        }
    }

}
