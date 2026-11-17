package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.observador.Observable;
import com.obligatorio.batallanaval.modelo.observador.Observador;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaBarcoDto;

@RestController
@SessionScope
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota extends PresentadorBase implements Observador {

    private static final int POSICION_PREDETERMINADA_BARCO_SELECCIONADO = 0;
    private Fachada fachada;
    private ConexionNavegador conexionNavegador;
    private Batalla batalla;
    private ProveedorOrientaciones proveedorOrientaciones;
    private OrientacionDespliegue orientacionDespliegue;

    public PresentadorDesplegarFlota(Fachada fachada, ConexionNavegador conexionNavegador,
            ProveedorOrientaciones proveedorOrientaciones) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
        this.proveedorOrientaciones = proveedorOrientaciones;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(
            @SessionAttribute(name = BATALLA_EN_SESION, required = false) Batalla batallaEnSesion)
            throws IngresoInvalidoException {
        if (batallaEnSesion == null) {
            return volverASalaOperaciones();
        }
        batalla = batallaEnSesion;
        if (batalla.getEstadoBatalla() != NombreEstadoBatalla.PREPARACION) {
            return redirigirABatalla(batalla);
        }
        orientacionDespliegue = proveedorOrientaciones.getOrientacion(batalla.getLugar());
        orientacionDespliegue.agregarObservador(this);
        batalla.agregarObservador(this);
        return comandosIniciales();
    }

    @PostMapping("/finalizar")
    public void finalizar() {
        if (batalla != null)
            batalla.quitarObservador(this);
        if (orientacionDespliegue != null)
            orientacionDespliegue.quitarObservador(this);
    }

    @PostMapping("/cambiarOrientacion")
    public Commands cambiarOrientacion(@RequestParam Orientacion orientacion)
            throws IngresoInvalidoException {
        orientacionDespliegue.cambiar(orientacion);
        return Commands.create(leyendaDeAccion());
    }

    @PostMapping("/clickEnAguasHumano")
    public Commands ubicarBarco(@RequestParam int fila, @RequestParam int columna,
            @RequestParam Orientacion orientacion)
            throws IngresoInvalidoException {
        Barco barco = batalla.ubicarProximoBarcoHumano(fila, columna, orientacion);
        if (barco == null) {
            throw new IngresoInvalidoException("No se pudo ubicar el barco");
        }
        orientacionDespliegue.cambiar(orientacion);
        return comandosDeFlota();
    }

    @PostMapping("/clickEnAguasMaquina")
    public void clickEnAguasMaquina()
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("No puede ubicar barcos en aguas enemigas");
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws IngresoInvalidoException {
        batalla.quitarObservador(this);
        batalla.librarBatalla();
        return redirigir(URL_LIBRAR_BATALLA);
    }

    // ============================== Command ================================

    private Command leyendaDeAccion() throws IngresoInvalidoException {
        Barco barco = batalla.getProximoBarcoParaDesplegar();
        String texto = barco == null
                ? "Batalla preparada"
                : "Posicione su " + barco.getNombreCategoria()
                        + " en forma " + orientacionDespliegue.getOrientacion().name();

        return leyendaDeAccion(texto);
    }

    private Command barcoSeleccionado(int pos) {
        return new Command("barcoSeleccionado", pos);
    }

    private Command orientacion() {
        return new Command("orientacion", orientacionDespliegue.getOrientacion().name());
    }

    private Command barcosDisponibles() throws IngresoInvalidoException {
        List<Barco> barcos = batalla.getBarcosDeFlotaNoDesplegadosOrdenadosPorTamanioDesc();
        if (barcos == null || barcos.contains(null)) {
            return new Command("barcosDisponibles", new ArrayList<>());
        }
        return new Command("barcosDisponibles", CategoriaBarcoDto.barcoAlistaDtos(barcos));
    }

    // --------------------- Métodos accesorios Command ------------------------

    private Commands comandosIniciales()
            throws IngresoInvalidoException {
        Commands respuesta = Commands.create(inicializarTablero(batalla),
                titulo("Desplegando la Flota"),
                lugarDeCombate(batalla),
                boton("botonParaIniciarLaBatalla", "Librar batalla"), boton("botonParaVolverASalaDeOperaciones",
                        "Volver a la sala de operaciones"));

        respuesta.getCommands().addAll(comandosDeFlota().getCommands());
        return respuesta;
    }

    private Commands comandosDeFlota() throws IngresoInvalidoException {
        Commands respuesta = Commands.create(
                orientacion(),
                barcosDisponibles(),
                barcoSeleccionado(POSICION_PREDETERMINADA_BARCO_SELECCIONADO),
                leyendaDeAccion());
        agregarComandosConValorDto(respuesta, batalla.getCeldasConBarcosHumanos(), ICONO_BARCO, AGUAS_PROPIAS);
        return respuesta;
    }

    @Override
    public void actualizar(Object evento, Observable origen) throws IngresoInvalidoException {
        if (evento.equals(Batalla.Eventos.modificacionEnBatalla)
                || evento.equals(OrientacionDespliegue.Eventos.cambioOrientacion)) {
            if (batalla.getEstadoBatalla() != NombreEstadoBatalla.PREPARACION) {
                batalla.quitarObservador(this);
                return;
            }
            conexionNavegador.enviarJSON(comandosDeFlota());
        }
    }
}
