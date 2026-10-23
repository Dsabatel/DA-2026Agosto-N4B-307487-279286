package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class FabricaTactica {

    public static Tactica crearTactica(CategoriaTactica categoriaTactica) throws IngresoInvalidoException {

        if (Utilidad.contieneNulosOVacios(categoriaTactica)) {
            throw new IngresoInvalidoException(
                    "Error en la creación de la táctica. La categoría de táctica es obligatoria.");
        }

        categoriaTactica.validar();

        switch (categoriaTactica.getNombre()) {
            case "Secuencial":
                return new Secuencial();
            case "Espiral":
                return new Espiral();
            case "Caza y ataque":
                return new CazaAtaque();
            default:
                throw new IngresoInvalidoException(
                        "No existe una táctica para la categoría indicada.");
        }
    }
}
