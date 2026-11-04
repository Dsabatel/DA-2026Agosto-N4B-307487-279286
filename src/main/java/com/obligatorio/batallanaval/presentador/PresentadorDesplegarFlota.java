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
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaBarcoDto;

@RestController
@SessionScope
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota extends PresentadorBase {

    private static final int POSICION_PREDETERMINADA_BARCO_SELECCIONADO = 0;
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
            return volverASalaOperaciones();
        }
        if (batalla.getEstadoBatalla() != NombreEstadoBatalla.PREPARACION) {
            return redirigirABatalla(batalla);
        }
        Commands respuesta = comandosIniciales(orientacion);
        agregarComandosConValorDto(respuesta, batalla.getCeldasConBarcosHumanos(), ICONO_BARCO, AGUAS_PROPIAS);
        return respuesta;
    }

    @PostMapping("/cambiarOrientacion")
    public Commands cambiarOrientacion(@RequestParam Orientacion orientacion)
            throws IngresoInvalidoException {
        return Commands.create(leyendaDeAccion(orientacion));
    }

    @PostMapping("/clickEnAguasHumano")
    public Commands ubicarBarco(@RequestParam int fila, @RequestParam int columna,
            @RequestParam Orientacion orientacion)
            throws IngresoInvalidoException {
        batalla.ubicarProximoBarcoHumano(fila, columna, orientacion);
        Commands respuesta = Commands.create();
        agregarComandosConValorDto(respuesta, batalla.getCeldasConBarcosHumanos(), ICONO_BARCO, AGUAS_PROPIAS);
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
        return Commands.create(redirigir(urlConLugar(URL_LIBRAR_BATALLA, batalla.getLugar())));
    }

    // ============================== Command ================================

    private Command leyendaDeAccion(Orientacion orientacion) throws IngresoInvalidoException {
        Barco barco = batalla.getProximoBarcoParaDesplegar();
        String texto = barco == null
                ? "Batalla preparada"
                : "Posicione su " + barco.getNombreCategoria()
                        + " en forma " + orientacion.name();

        return leyendaDeAccion(texto);
    }

    private Command barcoSeleccionado(int pos) {
        return new Command("barcoSeleccionado", pos);
    }

    private Command orientacion(Orientacion orientacion) {
        return new Command("orientacion", orientacion.name());
    }

    private Command barcosDisponibles() throws IngresoInvalidoException {
        List<Barco> barcos = batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc();
        if (barcos == null || barcos.contains(null)) {
            return new Command("barcosDisponibles", new ArrayList<>());
        }
        return new Command("barcosDisponibles", CategoriaBarcoDto.barcoAlistaDtos(barcos));
    }

    // --------------------- Métodos accesorios Command ------------------------

    private Commands comandosIniciales(Orientacion orientacion)
            throws IngresoInvalidoException {
        return Commands.create(
                titulo("Desplegando la Flota"),
                lugarDeCombate(batalla),
                barcosDisponibles(),
                orientacion(orientacion),
                barcoSeleccionado(POSICION_PREDETERMINADA_BARCO_SELECCIONADO),
                leyendaDeAccion(orientacion),
                inicializarTablero(batalla),
                boton("botonParaIniciarLaBatalla", "Librar batalla"),
                boton("botonParaVolverASalaDeOperaciones",
                        "Volver a la sala de operaciones"));
    }
}
