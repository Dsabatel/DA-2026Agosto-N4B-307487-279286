package com.obligatorio.batallanaval.presentador;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BatallaSalaOperacionesDto;

@RestController
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones extends PresentadorBase {

    private Fachada fachada;

    public PresentadorSalaOperaciones(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar() {
        return Commands.create(totalBatallasGanadas(),
                totalBatallasPerdidas(),
                exitoDeLaCampania(),
                batallas(),
                boton("botonParaIniciarNuevaBatalla", "Iniciar nueva batalla"),
                boton("botonParaAccederALaBatalla", "Entrar >"),
                titulo("Sala de operaciones"));
    }

    // ============================== Command ================================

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
        String pagina = batalla.getEstadoBatalla() == NombreEstadoBatalla.PREPARACION
                ? URL_DESPLEGAR_FLOTA
                : URL_LIBRAR_BATALLA;
        return pagina + "?lugar=" + URLEncoder.encode(batalla.getLugar(), StandardCharsets.UTF_8);
    }

    private Command exitoDeLaCampania() {
        return new Command("exitoDeLaCampania", fachada.exitoCampania());
    }

    private Command totalBatallasPerdidas() {
        return new Command("totalBatallasPerdidas", fachada.contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA));
    }

    private Command totalBatallasGanadas() {
        return new Command("totalBatallasGanadas", fachada.contarBatallasEnEstado(NombreEstadoBatalla.GANADA));
    }
}
