package com.obligatorio.batallanaval.modelo.precarga;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

public class DatosPrueba {

    private final Fachada fachada;

    public DatosPrueba(Fachada fachada) {
        this.fachada = fachada;
    }

    public void cargar() throws IngresoInvalidoException {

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

        // 1 (En preparación, sin barcos desplegados)

        List<CategoriaBarco> categoriasBarcoFlota1 = new ArrayList<>();
        categoriasBarcoFlota1.add(portaviones);
        categoriasBarcoFlota1.add(acorazado);

        fachada.agregarBatalla("Bahía del trueno", cazaAtaque, 6, 12, categoriasBarcoFlota1);

        // 2 (En Preparación, con barcos desplegados)

        List<CategoriaBarco> categoriasBarcoFlota2 = new ArrayList<>();
        categoriasBarcoFlota2.add(portaviones);
        categoriasBarcoFlota2.add(acorazado);
        categoriasBarcoFlota2.add(acorazado);

        Batalla batalla2 = fachada.agregarBatalla("Paso de las Sombras", espiral, 8, 8, categoriasBarcoFlota2);
        batalla2.ubicarProximoBarcoHumano(0, 0, Orientacion.VERTICAL);
        batalla2.ubicarProximoBarcoHumano(7, 0, Orientacion.HORIZONTAL);
        batalla2.ubicarProximoBarcoHumano(4, 2, Orientacion.HORIZONTAL);

        // 3 (En combate, sin disparos)

        List<CategoriaBarco> categoriasBarcoFlota3 = new ArrayList<>();
        categoriasBarcoFlota3.add(acorazado);
        categoriasBarcoFlota3.add(submarino);
        categoriasBarcoFlota3.add(submarino);
        categoriasBarcoFlota3.add(destructor);

        Batalla batalla3 = fachada.agregarBatalla("Islas lejanas", secuencial, 7, 11, categoriasBarcoFlota3);
        batalla3.ubicarProximoBarcoHumano(3, 0, Orientacion.HORIZONTAL);
        batalla3.ubicarProximoBarcoHumano(9, 0, Orientacion.VERTICAL);
        batalla3.ubicarProximoBarcoHumano(10, 5, Orientacion.HORIZONTAL);
        batalla3.ubicarProximoBarcoHumano(0, 6, Orientacion.HORIZONTAL);
        batalla3.librarBatalla();

        // 4 (En combate, con disparos)

        List<CategoriaBarco> categoriasBarcoFlota4 = new ArrayList<>();
        categoriasBarcoFlota4.add(portaviones);
        categoriasBarcoFlota4.add(submarino);

        Batalla batalla4 = fachada.agregarBatalla("Mar de cristal", cazaAtaque, 12, 8, categoriasBarcoFlota4);
        batalla4.ubicarProximoBarcoHumano(2, 1, Orientacion.HORIZONTAL);
        batalla4.ubicarProximoBarcoHumano(7, 4, Orientacion.HORIZONTAL);
        batalla4.librarBatalla();
        batalla4.gestionarRonda(2, 1);
        batalla4.gestionarRonda(7, 1);
        batalla4.gestionarRonda(7, 11);

        // 5 (Ganada)

        List<CategoriaBarco> categoriasBarcoFlota5 = new ArrayList<>();
        categoriasBarcoFlota5.add(destructor);
        categoriasBarcoFlota5.add(destructor);
        categoriasBarcoFlota5.add(destructor);
        categoriasBarcoFlota5.add(crucero);
        categoriasBarcoFlota5.add(destructor);

        Batalla batalla5 = fachada.agregarBatalla("Estrecho del viento", secuencial, 10, 10, categoriasBarcoFlota5);
        batalla4.ubicarProximoBarcoHumano(9, 9, Orientacion.HORIZONTAL);
        batalla4.ubicarProximoBarcoHumano(0, 0, Orientacion.HORIZONTAL);
        batalla4.ubicarProximoBarcoHumano(3, 3, Orientacion.HORIZONTAL);
        batalla4.ubicarProximoBarcoHumano(6, 2, Orientacion.VERTICAL);
        batalla4.ubicarProximoBarcoHumano(9, 0, Orientacion.HORIZONTAL);

        // 6 (Perdida)

        List<CategoriaBarco> categoriasBarcoFlota6 = new ArrayList<>();
        categoriasBarcoFlota6.add(destructor);
        categoriasBarcoFlota6.add(submarino);
        categoriasBarcoFlota6.add(destructor);
        categoriasBarcoFlota6.add(crucero);

        fachada.agregarBatalla("", cazaAtaque, 12, 12, categoriasBarcoFlota6);
    }
}
