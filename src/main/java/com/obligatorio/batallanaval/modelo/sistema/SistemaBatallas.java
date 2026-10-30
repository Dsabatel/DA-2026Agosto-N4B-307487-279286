package com.obligatorio.batallanaval.modelo.sistema;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class SistemaBatallas {
    private List<Batalla> batallas = new ArrayList<>();

    // CU02 parte 1: busca una batalla por lugar (sin importar mayúsculas).
    // Se usa para detectar lugares repetidos y para no repetir un lugar generado al azar.
    public Batalla getBatalla(String lugar) {
        if (!Utilidad.contieneNulosOVacios(lugar, batallas)) {
            String lugarBuscado = lugar.trim();
            for (Batalla batalla : batallas) {
                if (batalla.getLugar().equalsIgnoreCase(lugarBuscado)) {
                    return batalla;
                }
            }
        }
        return null;
    }

    // CU02 parte 1 (pasos 3 y 4): crea la batalla "En preparación" y la agrega a la lista.
    // Si alguna validación falla lanza IngresoInvalidoException y la batalla no se agrega.
    public Batalla agregarBatalla(String lugar, CategoriaTactica categoriaTactica, int x, int y,
            List<CategoriaBarco> categoriasBarcoFlota)
            throws IngresoInvalidoException {

        String lugarAsignado = resolverLugar(lugar);

        Batalla nueva = new Batalla(lugarAsignado, categoriaTactica, x, y, categoriasBarcoFlota);

        nueva.validar();
        batallas.add(nueva);
        return nueva;
    }

    // CU02 parte 1 (flujos alternativos del paso 3):
    // - lugar vacío: genera uno aleatorio que no esté usado.
    // - lugar repetido: lanza "No se puede librar más de una batalla en el mismo lugar...".
    private String resolverLugar(String lugar) throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(lugar)) {
            String lugarGenerado;
            do {
                lugarGenerado = generarLugarAleatorio();
            } while (getBatalla(lugarGenerado) != null);

            return lugarGenerado;
        }
        String lugarIngresado = lugar.trim();
        if (getBatalla(lugarIngresado) != null) {
            throw new IngresoInvalidoException(
                    "No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
        }
        return lugarIngresado;
    }

    // CU02 parte 1 (flujo alternativo del paso 3): texto aleatorio de 6 letras mayúsculas.
    private String generarLugarAleatorio() {
        StringBuilder lugar = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            char letra = (char) ('A' + ThreadLocalRandom.current().nextInt(26));
            lugar.append(letra);
        }
        return lugar.toString();
    }
}
