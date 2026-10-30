package com.obligatorio.batallanaval.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@RestController
@RequestMapping("/nuevaBatalla")
public class PresentadorNuevaBatalla {

    private Fachada fachada;

    public PresentadorNuevaBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("HOLA");
    }
}
