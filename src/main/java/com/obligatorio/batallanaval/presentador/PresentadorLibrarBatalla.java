package com.obligatorio.batallanaval.presentador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.observador.Observable;
import com.obligatorio.batallanaval.modelo.observador.Observador;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@RestController
@SessionScope
@RequestMapping("/librarBatalla")
public class PresentadorLibrarBatalla extends PresentadorBase implements Observador {

    private Fachada fachada;
    private ConexionNavegador conexionNavegador;
    private Batalla batalla;

    public PresentadorLibrarBatalla(Fachada fachada, ConexionNavegador conexionNavegador) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(
            @SessionAttribute(name = BATALLA_EN_SESION, required = false) Batalla batallaEnSesion)
            throws IngresoInvalidoException {
        if (batallaEnSesion == null) {
            return volverASalaOperaciones();
        }
        if (batalla != null) {
            batalla.quitarObservador(this);
        }
        batalla = batallaEnSesion;
        if (batalla.getEstadoBatalla() == NombreEstadoBatalla.PREPARACION) {
            return redirigirABatalla(batalla);
        }
        batalla.agregarObservador(this);
        return comandosIniciales();
    }

    @PostMapping("/finalizar")
    public void finalizar() {
        if (batalla != null)
            batalla.quitarObservador(this);
    }

    @PostMapping("/clickEnAguasHumano")
    public void clickEnAguasHumano()
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("No puede disparar en aguas propias");
    }

    @PostMapping("/clickEnAguasMaquina")
    public Commands disparar(@RequestParam int fila, @RequestParam int columna)
            throws IngresoInvalidoException {
        if (batalla == null) {
            throw new IngresoInvalidoException("No se puede disparar");
        }
        batalla.gestionarRonda(fila, columna);

        return comandosDeCombate();
    }

    private Command estadoBatalla() {
        return new Command("estadoBatalla", etiquetaDeEstado(batalla.getEstadoBatalla()));
    }

    private Command claseEstadoBatalla() {
        return new Command("claseEstadoBatalla", claseDeEstado(batalla.getEstadoBatalla()));
    }

    private Command ronda() {
        return new Command("ronda", batalla.ronda());
    }

    // --------------------- Métodos accesorios Command ------------------------

    private void poblarOceanoMaquina(Commands respuesta) throws IngresoInvalidoException {
        agregarComandosConValorDto(respuesta, batalla.getCeldasConImpactoAguaMaquina(), ICONO_AGUA, AGUAS_ENEMIGAS);
        agregarComandosConValorDto(respuesta, batalla.getCeldasConImpactoBarcoMaquina(), ICONO_IMPACTO, AGUAS_ENEMIGAS);
        agregarComandosConValorDto(respuesta, batalla.getCeldasMaquinaReveladas(), ICONO_BARCO, AGUAS_ENEMIGAS);
    }

    private void poblarOceanoHumano(Commands respuesta) throws IngresoInvalidoException {
        agregarComandosConValorDto(respuesta, batalla.getCeldasConImpactoAguaHumano(), ICONO_AGUA, AGUAS_PROPIAS);
        agregarComandosConValorDto(respuesta, batalla.getCeldasConImpactoBarcoHumano(), ICONO_IMPACTO, AGUAS_PROPIAS);
        agregarComandosConValorDto(respuesta, batalla.getCeldasConPartesSanasBarcoHumano(), ICONO_BARCO, AGUAS_PROPIAS);
    }

    private void resolverEnvioDeComandoBajasMaquina(Commands respuesta) {
        List<Integer> tamanios = batalla.getBajasMaquina();
        if (tamanios == null || tamanios.isEmpty()) {
            return;
        }
        respuesta.add(new Command("bajasEnemigas", generarTextoBajas(tamanios)));
    }

    private String generarTextoBajas(List<Integer> tamanios) {
        String bajas = "";
        boolean esPrimero = true;
        for (Integer integer : tamanios) {
            if (!esPrimero) {
                bajas += " ";
            }
            bajas += "{" + integer + "}";
            esPrimero = false;
        }
        return bajas;
    }

    private Commands comandosIniciales()
            throws IngresoInvalidoException {
        Commands respuesta = Commands.create(inicializarTablero(batalla), titulo(batalla.getLugar()),
                boton("botonParaVolverASalaDeOperaciones", "Volver a la sala de operaciones"));
        respuesta.getCommands().addAll(comandosDeCombate().getCommands());
        return respuesta;
    }

    private Commands comandosDeCombate() throws IngresoInvalidoException {
        Commands respuesta = Commands.create(ronda(), estadoBatalla(), claseEstadoBatalla());
        poblarOceanoHumano(respuesta);
        poblarOceanoMaquina(respuesta);
        resolverEnvioDeComandoBajasMaquina(respuesta);
        return respuesta;
    }

    @Override
    public void actualizar(Object evento, Observable origen) throws IngresoInvalidoException {
        if (evento.equals(Batalla.Eventos.modificacionEnBatalla)) {
            conexionNavegador.enviarJSON(comandosDeCombate());
        }
    }
}
