package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.TextoDto;
import com.obligatorio.batallanaval.utilidad.Utilidad;

@RestController
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {

    private final String ORIENTACION_PREDETERMINDA = "Horizontal";
    private final int POSICION_PREDETERMINADA = 0;
    private Batalla batalla;
    private Fachada fachada;

    public PresentadorDesplegarFlota(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(@RequestParam String lugar)
            throws IngresoInvalidoException {
        Batalla batalla = fachada.getBatalla(lugar);
        if (Utilidad.contieneNulosOVacios(batalla)) {
            return Commands.create(volverAPresentadorSalaOperaciones("/salaDeOperaciones.html"));
        }
        return Commands.create(titulo(), lugarDeCombate(), barcosDisponibles(), orientacion(ORIENTACION_PREDETERMINDA),
                barcoSeleccionado(POSICION_PREDETERMINADA),
                leyendaDeAccion(ORIENTACION_PREDETERMINDA, batalla.getProximoBarcoParaDesplegar()));
    }

    private Command leyendaDeAccion(String orientacion, Barco barco) throws IngresoInvalidoException {
        return new Command("leyendaDeAccion",
                "Posicione su " + barco.getNombreCategoria() + " en forma " + orientacion);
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

    private Command lugarDeCombate() {
        return new Command("lugarDeCombate", batalla.getLugar());
    }

    private Command barcosDisponibles() throws IngresoInvalidoException {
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

}
