package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// import org.springframework.http.MediaType;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
// import com.obligatorio.batallanaval.modelo.observador.Observable;
// import com.obligatorio.batallanaval.modelo.observador.Observador;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BatallaSalaOperacionesDto;

@RestController
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones extends PresentadorBase /* implements Observador */ {

    private Fachada fachada;
    // private ConexionNavegador conexionNavegador;

    public PresentadorSalaOperaciones(Fachada fachada) {
        this.fachada = fachada;
        // this.conexionNavegador = conexionNavegador;
    }

    // @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    // public SseEmitter registrarSSE() {
    //     conexionNavegador.conectarSSE();
    //     return conexionNavegador.getConexionSSE();
    // }

    @PostMapping("/iniciar")
    public Commands iniciar() {
        // observarBatallas();
        return comandosDeSala();
    }

    // ============================== Command ================================

    // private void observarBatallas() {
    //     List<Batalla> batallas = fachada.getBatallas();
    //     if (batallas == null) {
    //         return;
    //     }
    //     for (Batalla batalla : batallas) {
    //         if (batalla != null) {
    //             batalla.agregarObservador(this);
    //         }
    //     }
    // }

    private Commands comandosDeSala() {
        int ganadas = fachada.contarBatallasEnEstado(NombreEstadoBatalla.GANADA);
        int perdidas = fachada.contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA);

        return Commands.create(totalBatallasGanadas(ganadas),
                totalBatallasPerdidas(perdidas),
                exitoDeLaCampaniaPorcentaje(),
                exitoDeLaCampaniaTexto((ganadas + perdidas), ganadas),
                batallas(),
                boton("botonParaIniciarNuevaBatalla", "Iniciar nueva batalla"),
                boton("botonParaAccederALaBatalla", "Entrar >"),
                titulo("Sala de operaciones"));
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
        for (Batalla batalla : batallas) {
            dtos.add(new BatallaSalaOperacionesDto(batalla, etiquetaDeEstado(batalla.getEstadoBatalla()),
                    claseDeEstado(batalla.getEstadoBatalla()), urlParaEntrar(batalla)));
        }
        return dtos;// TODO revisar
    }

    private String urlParaEntrar(Batalla batalla) {
        return urlConLugar(paginaDeBatalla(batalla), batalla.getLugar());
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

    // @Override
    // public void actualizar(Object evento, Observable origen) {
    //     if (evento.equals(Batalla.Eventos.modificacionEnListaRondas)) {
    //         conexionNavegador.enviarJSON(comandosDeSala());
    //     }
    // }

}
