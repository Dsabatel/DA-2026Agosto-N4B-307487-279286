package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.observador.Observable;
import com.obligatorio.batallanaval.modelo.observador.Observador;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BatallaSalaOperacionesDto;

import jakarta.servlet.http.HttpSession;

@RestController
@SessionScope
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones extends PresentadorBase implements Observador {

    private Fachada fachada;
    private ConexionNavegador conexionNavegador;

    public PresentadorSalaOperaciones(Fachada fachada, ConexionNavegador conexionNavegador) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/iniciar")
    public Commands iniciar() {
        fachada.agregarObservador(this);
        Commands respuesta = comandosFijos();
        respuesta.getCommands().addAll(comandosQueCambian().getCommands());
        return respuesta;
    }

    @PostMapping("/entrar")
    public Commands entrar(@RequestParam int posicion, HttpSession sesion) throws IngresoInvalidoException {
        Batalla batalla = fachada.getBatallaEnPosicion(posicion);
        sesion.setAttribute(BATALLA_EN_SESION, batalla);
        return redirigirABatalla(batalla);
    }

    @PostMapping("/finalizar")
    public void finalizar() {
        fachada.quitarObservador(this);
    }

    // ============================== Command ================================

    private Commands comandosFijos() {
        return Commands.create(
                boton("botonParaIniciarNuevaBatalla", "Iniciar nueva batalla"),
                boton("botonParaAccederALaBatalla", "Entrar >"),
                titulo("Sala de operaciones"));
    }

    private Commands comandosQueCambian() {
        int ganadas = fachada.contarBatallasEnEstado(NombreEstadoBatalla.GANADA);
        int perdidas = fachada.contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA);

        return Commands.create(totalBatallasGanadas(ganadas),
                totalBatallasPerdidas(perdidas),
                exitoDeLaCampaniaPorcentaje(),
                exitoDeLaCampaniaTexto((ganadas + perdidas), ganadas),
                batallas());
    }

    private Command batallas() {
        List<Batalla> batallas = fachada.getBatallas();
        if (batallas == null || batallas.contains(null)) {
            return new Command("batallas", new ArrayList<>());
        }
        return new Command("batallas", listaDtos(batallas));
    }

    private List<BatallaSalaOperacionesDto> listaDtos(List<Batalla> batallas) {
        List<BatallaSalaOperacionesDto> dtos = new ArrayList<>();
        for (int posicion = 0; posicion < batallas.size(); posicion++) {
            Batalla batalla = batallas.get(posicion);
            dtos.add(new BatallaSalaOperacionesDto(batalla, etiquetaDeEstado(batalla.getEstadoBatalla()),
                    claseDeEstado(batalla.getEstadoBatalla()), posicion));
        }
        return dtos;
    }

    private Command exitoDeLaCampaniaPorcentaje() {
        return new Command("exitoDeLaCampaniaPorcentaje", fachada.exitoCampania());
    }

    private Command exitoDeLaCampaniaTexto(int total, int ganadas) {
        return new Command("exitoDeLaCampaniaTexto", "(" + ganadas + " de " + total + " batallas)");
    }

    private Command totalBatallasPerdidas(int perdidas) {
        return new Command("totalBatallasPerdidas", perdidas);
    }

    private Command totalBatallasGanadas(int ganadas) {
        return new Command("totalBatallasGanadas", ganadas);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento
                .equals(Fachada.Eventos.modificacionEnListaBatallasSistema)) {
            conexionNavegador.enviarJSON(comandosQueCambian());
        }
    }

}
