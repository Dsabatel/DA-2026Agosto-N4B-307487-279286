package com.obligatorio.batallanaval.modelo.sistema;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Barco;
import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class SistemaBatalla {
    private List<Batalla> batallas = new ArrayList<>();

    public Batalla agregarBatalla(String lugar, CategoriaTactica categoriaTactica, int x, int y,
            List<Barco> barcosParaFlota)
            throws IngresoInvalidoException {
        Batalla nuevo = new Batalla(lugar, categoriaTactica, x, y, barcosParaFlota);
        nuevo.validar();
        if (batallas.contains(nuevo))
            throw new IngresoInvalidoException("Ya existe la batalla");
        batallas.add(nuevo);
        return nuevo;
    }
}
