package com.obligatorio.batallanaval.modelo.precarga;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.Celda;
import com.obligatorio.batallanaval.modelo.DespliegueAleatorio;
import com.obligatorio.batallanaval.modelo.DespliegueFijo;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.Ronda;
import com.obligatorio.batallanaval.modelo.UbicacionBarco;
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

        fachada.agregarBatalla("Bahía del trueno", cazaAtaque, 6, 12, categoriasBarcoFlota1,
                new DespliegueAleatorio());

        // 2 (En Preparación, con barcos desplegados)

        List<CategoriaBarco> categoriasBarcoFlota2 = new ArrayList<>();
        categoriasBarcoFlota2.add(portaviones);
        categoriasBarcoFlota2.add(acorazado);
        categoriasBarcoFlota2.add(acorazado);

        Batalla batalla2 = fachada.agregarBatalla("Paso de las Sombras", espiral, 8, 8, categoriasBarcoFlota2,
                new DespliegueAleatorio());
        batalla2.ubicarProximoBarcoHumano(0, 0, Orientacion.VERTICAL);
        batalla2.ubicarProximoBarcoHumano(7, 0, Orientacion.HORIZONTAL);
        batalla2.ubicarProximoBarcoHumano(4, 2, Orientacion.HORIZONTAL);

        // 3 (En combate, sin disparos)

        List<CategoriaBarco> categoriasBarcoFlota3 = new ArrayList<>();
        categoriasBarcoFlota3.add(acorazado);
        categoriasBarcoFlota3.add(submarino);
        categoriasBarcoFlota3.add(submarino);
        categoriasBarcoFlota3.add(destructor);

        Batalla batalla3 = fachada.agregarBatalla("Islas lejanas", secuencial, 7, 11, categoriasBarcoFlota3,
                new DespliegueAleatorio());
        batalla3.ubicarProximoBarcoHumano(3, 0, Orientacion.HORIZONTAL);
        batalla3.ubicarProximoBarcoHumano(9, 0, Orientacion.VERTICAL);
        batalla3.ubicarProximoBarcoHumano(10, 5, Orientacion.HORIZONTAL);
        batalla3.ubicarProximoBarcoHumano(0, 6, Orientacion.HORIZONTAL);
        batalla3.librarBatalla();

        // 4 (En combate, con disparos)

        List<CategoriaBarco> categoriasBarcoFlota4 = new ArrayList<>();
        categoriasBarcoFlota4.add(portaviones);
        categoriasBarcoFlota4.add(submarino);

        Batalla batalla4 = fachada.agregarBatalla("Mar de cristal", cazaAtaque, 12, 8, categoriasBarcoFlota4,
                new DespliegueAleatorio());
        batalla4.ubicarProximoBarcoHumano(2, 1, Orientacion.HORIZONTAL);
        batalla4.ubicarProximoBarcoHumano(7, 4, Orientacion.HORIZONTAL);
        batalla4.librarBatalla();
        batalla4.gestionarRonda(2, 1);
        batalla4.gestionarRonda(7, 1);
        batalla4.gestionarRonda(7, 11);

        // 5 (Ganadas: la máquina hunde toda la flota humana)

        List<CategoriaBarco> categoriasBarcoFlota5a = new ArrayList<>();
        categoriasBarcoFlota5a.add(portaviones);
        categoriasBarcoFlota5a.add(acorazado);

        // Flota de la máquina en filas 7 y 9, lejos de los disparos humanos (fila 4)
        List<UbicacionBarco> ubicacionesMaquina5a = Arrays.asList(
                new UbicacionBarco(9, 0, Orientacion.HORIZONTAL),
                new UbicacionBarco(7, 0, Orientacion.HORIZONTAL));

        Batalla batalla5a = fachada.agregarBatalla("", secuencial, 10, 10,
                categoriasBarcoFlota5a, new DespliegueFijo(ubicacionesMaquina5a));
        // Flota humana en la fila 0: el secuencial de la máquina la recorre primero
        batalla5a.ubicarProximoBarcoHumano(0, 0, Orientacion.HORIZONTAL);
        batalla5a.ubicarProximoBarcoHumano(0, 6, Orientacion.HORIZONTAL);
        batalla5a.librarBatalla();
        // 10 disparos a la fila 4 (agua). La máquina hunde la flota humana en su
        // disparo 10
        for (int columna = 0; columna < 10; columna++) {
            batalla5a.gestionarRonda(4, columna);
        }

        // 5b (Ganadas: la máquina hunde toda la flota humana)

        List<CategoriaBarco> categoriasBarcoFlota5b = new ArrayList<>();
        categoriasBarcoFlota5b.add(acorazado);
        categoriasBarcoFlota5b.add(submarino);

        // Flota de la máquina en filas 7 y 9, lejos de los disparos humanos (fila 4)
        List<UbicacionBarco> ubicacionesMaquina5b = Arrays.asList(
                new UbicacionBarco(7, 0, Orientacion.HORIZONTAL),
                new UbicacionBarco(9, 0, Orientacion.HORIZONTAL));

        Batalla batalla5b = fachada.agregarBatalla("Estrecho del viento", secuencial, 10, 10,
                categoriasBarcoFlota5b, new DespliegueFijo(ubicacionesMaquina5b));
        // El secuencial de la máquina hunde el submarino en su disparo 2 y el acorazado
        // en su disparo 10
        batalla5b.ubicarProximoBarcoHumano(0, 6, Orientacion.HORIZONTAL);
        batalla5b.ubicarProximoBarcoHumano(0, 0, Orientacion.HORIZONTAL);
        batalla5b.librarBatalla();

        for (int columna = 0; columna < 10; columna++) {
            batalla5b.gestionarRonda(4, columna);
        }

        // 6 (Perdida: el humano hunde toda la flota de la máquina)

        List<CategoriaBarco> categoriasBarcoFlota6 = new ArrayList<>();
        categoriasBarcoFlota6.add(destructor);
        categoriasBarcoFlota6.add(submarino);
        categoriasBarcoFlota6.add(destructor);
        categoriasBarcoFlota6.add(crucero);

        Batalla batalla6 = fachada.agregarBatalla("", secuencial, 12, 12, categoriasBarcoFlota6,
                new DespliegueAleatorio());
        // Se ubican en orden de tamaño: crucero, submarino, destructor, destructor
        batalla6.ubicarProximoBarcoHumano(0, 0, Orientacion.HORIZONTAL);
        batalla6.ubicarProximoBarcoHumano(0, 4, Orientacion.HORIZONTAL);
        batalla6.ubicarProximoBarcoHumano(0, 8, Orientacion.HORIZONTAL);
        // Última celda del barrido de la máquina (11, 11)
        batalla6.ubicarProximoBarcoHumano(11, 11, Orientacion.HORIZONTAL);
        batalla6.librarBatalla();
        disparoBarridoCompleto(batalla6);

        // 6b (Perdida: el humano hunde toda la flota de la máquina)

        List<CategoriaBarco> categoriasBarcoFlota6b = new ArrayList<>();
        categoriasBarcoFlota6b.add(acorazado);
        categoriasBarcoFlota6b.add(submarino);

        Batalla batalla6b = fachada.agregarBatalla("Costa del silencio", secuencial, 8, 6,
                categoriasBarcoFlota6b, new DespliegueAleatorio());
        // La última celda del océano (5, 7) tiene un barco humano
        batalla6b.ubicarProximoBarcoHumano(0, 0, Orientacion.HORIZONTAL);
        batalla6b.ubicarProximoBarcoHumano(5, 6, Orientacion.HORIZONTAL);
        batalla6b.librarBatalla();
        disparoBarridoCompleto(batalla6b);

        // 6c (Perdida: el humano hunde toda la flota de la máquina)

        List<CategoriaBarco> categoriasBarcoFlota6c = new ArrayList<>();
        categoriasBarcoFlota6c.add(crucero);
        categoriasBarcoFlota6c.add(destructor);

        Batalla batalla6c = fachada.agregarBatalla("Golfo de plata", secuencial, 9, 7,
                categoriasBarcoFlota6c, new DespliegueAleatorio());
        // La última celda del océano (6, 8) tiene un barco humano
        batalla6c.ubicarProximoBarcoHumano(0, 0, Orientacion.HORIZONTAL);
        batalla6c.ubicarProximoBarcoHumano(6, 8, Orientacion.HORIZONTAL);
        batalla6c.librarBatalla();
        disparoBarridoCompleto(batalla6c);
    }

    private void disparoBarridoCompleto(Batalla batalla) throws IngresoInvalidoException {
        for (int fila = 0; fila < batalla.getAltoOceano(); fila++) {
            for (int columna = 0; columna < batalla.getAnchoOceano(); columna++) {
                if (batalla.getEstadoBatalla() != NombreEstadoBatalla.COMBATE) {
                    return;
                }
                batalla.gestionarRonda(fila, columna);
            }
        }
    }

}
