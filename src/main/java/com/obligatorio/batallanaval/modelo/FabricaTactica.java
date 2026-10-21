package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class FabricaTactica {

    public static Tactica crearTactica(CategoriaTactica categoriaTactica) throws IngresoInvalidoException {

        if (!Utilidad.contieneNulosOVacios(categoriaTactica)) {
            categoriaTactica.validar();
            if (categoriaTactica.getNombre().equalsIgnoreCase("Secuencial")) {
                return new Secuencial();
            }
            if (categoriaTactica.getNombre().equalsIgnoreCase("Espiral")) {
                return new Espiral();
            }
            if (categoriaTactica.getNombre().equalsIgnoreCase("Caza y ataque")) {
                return new CazaAtaque();
            }
        }
        return null;
    }

}
