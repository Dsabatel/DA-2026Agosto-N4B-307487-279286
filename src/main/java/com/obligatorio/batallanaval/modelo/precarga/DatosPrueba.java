package com.obligatorio.batallanaval.modelo.precarga;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

public class DatosPrueba {
    public static void cargar() throws IngresoInvalidoException {

        Fachada fachada = Fachada.getInstancia();

        // Carga de categorías de barcos
        CategoriaBarco portaaviones = fachada.agregarCategoriaBarco("Portaaviones", 5);
        CategoriaBarco acorazado = fachada.agregarCategoriaBarco("Acorazado", 4);
        fachada.agregarCategoriaBarco("Crucero", 3);
        fachada.agregarCategoriaBarco("Submarino", 2);
        fachada.agregarCategoriaBarco("Destructor", 1);

        // Carga de categorías de táctica
        CategoriaTactica secuencial = fachada.agregarCategoriaTactica("Secuencial");
        fachada.agregarCategoriaTactica("Espiral");
        fachada.agregarCategoriaTactica("Caza y ataque");

        // Carga de batallas
        List<Barco> barcosParaFlota1 = new ArrayList<>();
        Barco barco1 = new Barco(portaaviones);
        Barco barco2 = new Barco(acorazado);
        barcosParaFlota1.add(barco1);
        barcosParaFlota1.add(barco2);

        fachada.agregarBatalla("Bahía del trueno", secuencial, 10, 10, barcosParaFlota1);

    }
}
