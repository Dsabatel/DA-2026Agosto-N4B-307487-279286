package com.obligatorio.batallanaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.FormularioNuevaBatallaDTO;

@RestController
@RequestMapping("/nuevaBatalla")
public class PresentadorNuevaBatalla {
    private Fachada fachada = Fachada.getInstancia();

    // CU02 parte 1 (paso 2): la vista se abrió, se le mandan los datos del formulario.
    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        FormularioNuevaBatallaDTO formulario = new FormularioNuevaBatallaDTO(
                fachada.getCategoriasTactica(),
                fachada.getCategoriasBarco());
        return Commands.create(new Command("formularioNuevaBatalla", formulario));
    }

    // CU02 parte 1 (pasos 3 y 4): el usuario apretó "Continuar".
    // Las validaciones las hace el modelo; si falla, la excepción llega a la vista con status 299.
    @PostMapping("/continuar")
    public Commands continuar(
            @RequestParam(defaultValue = "") String lugar,
            @RequestParam(defaultValue = "") String tactica,
            @RequestParam(defaultValue = "0") int ancho,
            @RequestParam(defaultValue = "0") int alto,
            @RequestParam List<String> nombresBarco,
            @RequestParam List<Integer> cantidades)
            throws IngresoInvalidoException {
        CategoriaTactica categoriaTactica = fachada.getCategoriaTactica(tactica);
        List<CategoriaBarco> flota = armarFlota(nombresBarco, cantidades);
        Batalla batalla = fachada.agregarBatalla(lugar, categoriaTactica, ancho, alto, flota);
        return Commands.create(new Command("irADesplegarFlota", batalla.getLugar()));
    }

    // CU02 parte 1 (paso 3): repite cada tipo de barco tantas veces como su cantidad.
    private List<CategoriaBarco> armarFlota(List<String> nombresBarco, List<Integer> cantidades) {
        List<CategoriaBarco> flota = new ArrayList<>();
        for (int i = 0; i < nombresBarco.size(); i++) {
            CategoriaBarco categoriaBarco = fachada.getCategoriaBarco(nombresBarco.get(i));
            for (int j = 0; j < cantidades.get(i); j++) {
                flota.add(categoriaBarco);
            }
        }
        return flota;
    }
}
