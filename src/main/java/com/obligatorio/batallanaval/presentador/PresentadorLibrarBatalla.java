package com.obligatorio.batallanaval.presentador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@RestController
@SessionScope
@RequestMapping("/librarBatalla")
public class PresentadorLibrarBatalla extends PresentadorBase {

    private Fachada fachada;
    private Batalla batalla;

    public PresentadorLibrarBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(@RequestParam String lugar) throws IngresoInvalidoException {
        batalla = fachada.getBatalla(lugar);
        if (batalla == null) {
            return volverASalaOperaciones();
        }
        if (batalla.getEstadoBatalla() == NombreEstadoBatalla.PREPARACION) {
            return redirigirABatalla(batalla);
        }
        Commands respuesta = comandosIniciales();
        poblarOceanoHumano(respuesta);
        poblarOceanoMaquina(respuesta);
        resolverEnvioDeComandoBajasMaquina(respuesta);
        return respuesta;
    }

    @PostMapping("/clickEnAguasHumano")
    public void clickEnAguasHumano()
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("No puede disparar en aguas propias");
    }

    @PostMapping("/clickEnAguasMaquina")
    public Commands disparar(@RequestParam int fila, @RequestParam int columna)
            throws IngresoInvalidoException {
        batalla.gestionarRonda(fila, columna);// TODO en postman patea, no hay batalla.
        Commands respuesta = Commands.create(ronda(), estadoBatalla(), claseEstadoBatalla());
        poblarOceanoHumano(respuesta);
        poblarOceanoMaquina(respuesta);
        resolverEnvioDeComandoBajasMaquina(respuesta);
        return respuesta;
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
        return Commands.create(titulo(batalla.getLugar()),
                ronda(),
                estadoBatalla(),
                claseEstadoBatalla(),
                boton("botonParaVolverASalaDeOperaciones",
                        "Volver a la sala de operaciones"),
                inicializarTablero(batalla));
    }
}
