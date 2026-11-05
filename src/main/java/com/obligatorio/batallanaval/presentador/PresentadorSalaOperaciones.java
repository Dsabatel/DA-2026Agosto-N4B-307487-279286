package com.obligatorio.batallanaval.presentador;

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

}
