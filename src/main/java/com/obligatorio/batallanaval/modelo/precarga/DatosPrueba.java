package com.obligatorio.batallanaval.modelo.precarga;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

public class DatosPrueba {

    private static Fachada fachada;

    public DatosPrueba(Fachada fachada) {
        this.fachada = fachada;
    }

    public static void cargar() throws IngresoInvalidoException {

        // Carga de categorías de barcos
        CategoriaBarco portaviones = fachada.agregarCategoriaBarco("Portaviones", 5);
        CategoriaBarco acorazado = fachada.agregarCategoriaBarco("Acorazado", 4);
        CategoriaBarco crucero = fachada.agregarCategoriaBarco("Crucero", 3);
        CategoriaBarco submarino = fachada.agregarCategoriaBarco("Submarino", 2);
        CategoriaBarco destructor = fachada.agregarCategoriaBarco("Destructor", 1);

        // Carga de categorías de táctica
        CategoriaTactica secuencial = fachada.agregarCategoriaTactica("Secuencial");
        CategoriaTactica espiral = fachada.agregarCategoriaTactica("Espiral");
        CategoriaTactica cazaAtaque = fachada.agregarCategoriaTactica("Caza y ataque");

        // Carga de batallas

        // 1

        List<CategoriaBarco> categoriasBarcoFlota1 = new ArrayList<>();
        categoriasBarcoFlota1.add(portaviones);
        categoriasBarcoFlota1.add(acorazado);

        fachada.agregarBatalla("Bahía del trueno", cazaAtaque, 6, 12, categoriasBarcoFlota1);

        // 2

        List<CategoriaBarco> categoriasBarcoFlota2 = new ArrayList<>();
        categoriasBarcoFlota2.add(portaviones);
        categoriasBarcoFlota2.add(acorazado);
        categoriasBarcoFlota2.add(acorazado);

        fachada.agregarBatalla("Paso de las Sombras", espiral, 8, 8, categoriasBarcoFlota2);

        // 3

        List<CategoriaBarco> categoriasBarcoFlota3 = new ArrayList<>();
        categoriasBarcoFlota3.add(acorazado);
        categoriasBarcoFlota3.add(submarino);
        categoriasBarcoFlota3.add(submarino);
        categoriasBarcoFlota3.add(destructor);

        fachada.agregarBatalla("Islas lejanas", secuencial, 7, 11, categoriasBarcoFlota3);

        // 4

        List<CategoriaBarco> categoriasBarcoFlota4 = new ArrayList<>();
        categoriasBarcoFlota4.add(portaviones);
        categoriasBarcoFlota4.add(submarino);

        fachada.agregarBatalla("Mar de cristal", cazaAtaque, 12, 8, categoriasBarcoFlota4);

        // 5

        List<CategoriaBarco> categoriasBarcoFlota5 = new ArrayList<>();
        categoriasBarcoFlota5.add(destructor);
        categoriasBarcoFlota5.add(destructor);
        categoriasBarcoFlota5.add(destructor);
        categoriasBarcoFlota5.add(crucero);
        categoriasBarcoFlota5.add(destructor);

        fachada.agregarBatalla("Estrecho del viento", secuencial, 10, 10, categoriasBarcoFlota5);
    }
}
