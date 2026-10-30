package com.obligatorio.batallanaval.presentador.dtos;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.Flota;
import com.obligatorio.batallanaval.modelo.Oceano;

// Todo lo que la vista necesita para dibujar el formulario "Preparar una nueva batalla".
// Existe para no mandarle objetos del modelo a la vista (MVP - vista pasiva):
// la vista recibe solo datos simples ya listos para mostrar.
public class FormularioNuevaBatallaDTO {
    private List<String> tacticas = new ArrayList<>();
    private List<CategoriaBarcoDTO> tiposBarco = new ArrayList<>();
    // Los límites salen del modelo (Experto): si cambia la regla, se cambia en un solo lugar.
    private int cantidadMinima = 0;
    private int cantidadMaxima = Flota.getCantidadBarcosPorCategoria();
    private int celdasMinimas = Oceano.getMinimoCeldas();
    private int celdasMaximas = Oceano.getMaximoCeldas();

    // Traduce las listas del modelo a datos simples para la vista.
    // De las tácticas alcanza con el nombre; de los barcos hace falta nombre y tamaño.
    public FormularioNuevaBatallaDTO(List<CategoriaTactica> categoriasTactica,
            List<CategoriaBarco> categoriasBarco) {
        for (CategoriaTactica categoriaTactica : categoriasTactica) {
            tacticas.add(categoriaTactica.getNombre());
        }
        for (CategoriaBarco categoriaBarco : categoriasBarco) {
            tiposBarco.add(new CategoriaBarcoDTO(categoriaBarco));
        }
    }

    // Los getters son obligatorios: Spring los usa para convertir el DTO a JSON.
    public List<String> getTacticas() {
        return tacticas;
    }

    public List<CategoriaBarcoDTO> getTiposBarco() {
        return tiposBarco;
    }

    public int getCantidadMinima() {
        return cantidadMinima;
    }

    public int getCantidadMaxima() {
        return cantidadMaxima;
    }

    public int getCeldasMinimas() {
        return celdasMinimas;
    }

    public int getCeldasMaximas() {
        return celdasMaximas;
    }
}
