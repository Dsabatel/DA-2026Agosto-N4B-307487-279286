package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BatallaSalaOperacionesDto;
import com.obligatorio.batallanaval.utilidad.Utilidad;

@RestController
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones {

    private Fachada fachada;

    public PresentadorSalaOperaciones(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar() throws IngresoInvalidoException {
        return Commands.create(totalBatallasGanadas(),
                totalBatallasPerdidas(),
                exitoDeLaCampania(),
                batallas(),
                botonParaIniciarNuevaBatalla(),
                botonParaAccederALaBatalla());
    }

    private Command botonParaAccederALaBatalla() {
        return new Command("botonParaAccederALaBatalla", "Entrar");
    }

    private Command botonParaIniciarNuevaBatalla() {
        return new Command("botonParaIniciarNuevaBatalla", "Iniciar nueva batalla");
    }

    @PostMapping("/seleccionarBatalla")
    public Commands seleccionar(@RequestParam String lugar) throws IngresoInvalidoException {
        Batalla batalla = fachada.getBatalla(lugar);
        if (Utilidad.contieneNulosOVacios(batalla)) {
            throw new IngresoInvalidoException("La batalla no existe");
        }
        String l = batalla.getLugar().toString();
        if (batalla.enPreparacion()) {
            return Commands.create(desplegarFlota(l));
        }
        return Commands.create(librarBatalla(l));
    }

    private Command batallas() throws IngresoInvalidoException {
        List<Batalla> batallas = fachada.getBatallas();
        if (Utilidad.contieneNulosOVacios(batallas)) {
            return new Command("batallas", new ArrayList<>());
        }
        return new Command("batallas", BatallaSalaOperacionesDto.listaDtos(batallas));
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

    private Command desplegarFlota(String lugar) {
        return new Command("desplegarFlota", lugar);
    }

    private Command librarBatalla(String lugar) {
        return new Command("librarBatalla", lugar);
    }
}
