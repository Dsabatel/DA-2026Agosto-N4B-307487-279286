package com.obligatorio.batallanaval.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@RestController
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {

    private Batalla batalla;
    private Fachada fachada;

    public PresentadorDesplegarFlota(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar(@RequestParam String lugar) throws IngresoInvalidoException {

        Batalla batalla = fachada.getBatalla(lugar);

        return Commands.create();
    }
}
