package com.obligatorio.batallanaval.modelo.precarga;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.Flota;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;

public class DatosPrueba {
    public static void cargar() throws IngresoInvalidoException {

        Fachada fachada = Fachada.getInstancia();

        // Carga de categorías de barcos
        fachada.agregarCategoriaBarco("Portaaviones", 5);
        fachada.agregarCategoriaBarco("Acorazado", 4);
        fachada.agregarCategoriaBarco("Crucero", 3);
        fachada.agregarCategoriaBarco("Submarino", 2);
        fachada.agregarCategoriaBarco("Destructor", 1);

        // Carga de categorías de táctica
        fachada.agregarCategoriaTactica("Secuencial");
        fachada.agregarCategoriaTactica("Espiral");
        fachada.agregarCategoriaTactica("Caza y ataque");
        
        // Carga de batallas
        CategoriaTactica categoriaTactica = fachada.getCategoriasTactica().get(0);
        Barco barco1 = new Barco("Portaviones");
        Barco barco2 = new Barco("Acorazado");
        Flota flota = new Flota(barco1, barco2);
       
        fachada.agregarBatalla("Bahía del trueno", categoriaTactica, 10, 10, flota);



    }
}
