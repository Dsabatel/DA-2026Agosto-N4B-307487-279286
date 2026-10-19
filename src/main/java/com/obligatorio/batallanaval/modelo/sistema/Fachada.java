package com.obligatorio.batallanaval.modelo.sistema;

import java.util.List;

import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.Flota;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Fachada {
    private SistemaCatalogos sCatalogos = new SistemaCatalogos();
    private SistemaBatalla sBatalla = new SistemaBatalla();

    private static Fachada instancia;

    private Fachada() {
    }

    public static synchronized Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public CategoriaBarco agregarCategoriaBarco(String nombre, int tamanio) throws IngresoInvalidoException {
        return sCatalogos.agregarCategoriaBarco(nombre, tamanio);
    }

    public CategoriaTactica agregarCategoriaTactica(String nombre) throws IngresoInvalidoException {
        return sCatalogos.agregarCategoriaTactica(nombre);
    }

    public void agregarBatalla(String string, CategoriaTactica categoriaTactica, int i, int j, Flota flota) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarBatalla'");
    }

    public List<CategoriaTactica> getCategoriasTactica() {
        return sCatalogos.getCategoriasTactica();
    }

    public CategoriaBarco getCategoriaBarco(String barco) {
     return sCatalogos.getCategoriaBarco(barco);
    }
}
