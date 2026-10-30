package com.obligatorio.batallanaval.modelo.sistema;

import java.util.List;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

public class Fachada {
    private SistemaCatalogos sCatalogos = new SistemaCatalogos();
    private SistemaBatallas sBatalla = new SistemaBatallas();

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

    // CU02 parte 1 (pasos 3 y 4): punto de entrada para crear la batalla desde el presentador.
    // Solo deriva a SistemaBatallas, que valida y la agrega.
    public Batalla agregarBatalla(String lugar, CategoriaTactica categoriaTactica, int x, int y,
            List<CategoriaBarco> categoriasBarcoFlota) throws IngresoInvalidoException {
        return sBatalla.agregarBatalla(lugar, categoriaTactica, x, y, categoriasBarcoFlota);
    }

    // CU02 parte 1 (paso 2): el presentador pide los tipos de barco para armar el formulario.
    // La Fachada no tiene la lista, solo deriva a SistemaCatalogos.
    public List<CategoriaBarco> getCategoriasBarco() {
        return sCatalogos.getCategoriasBarco();
    }

    // CU02 parte 1 (paso 2): el presentador pide las tácticas para el desplegable.
    public List<CategoriaTactica> getCategoriasTactica() {
        return sCatalogos.getCategoriasTactica();
    }

    // CU02 parte 1 (paso 3): el presentador convierte el nombre de la táctica en el objeto.
    public CategoriaTactica getCategoriaTactica(String nombre) {
        return sCatalogos.getCategoriaTactica(nombre);
    }

    // CU02 parte 1 (paso 3): el presentador convierte el nombre del barco en el objeto.
    public CategoriaBarco getCategoriaBarco(String nombre) {
        return sCatalogos.getCategoriaBarco(nombre);
    }

}
