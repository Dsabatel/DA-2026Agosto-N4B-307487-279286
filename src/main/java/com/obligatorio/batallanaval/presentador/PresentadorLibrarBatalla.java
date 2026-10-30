package com.obligatorio.batallanaval.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@RestController
@SessionScope
@RequestMapping("/librarBatalla")
public class PresentadorLibrarBatalla {

    private Fachada fachada;

    public PresentadorLibrarBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("HOLA");
    }
}
