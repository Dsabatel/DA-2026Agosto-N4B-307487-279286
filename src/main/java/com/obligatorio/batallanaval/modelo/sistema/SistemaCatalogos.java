package com.obligatorio.batallanaval.modelo.sistema;

import java.util.ArrayList;
import java.util.List;

import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class SistemaCatalogos {
    private List<CategoriaBarco> categoriasBarco = new ArrayList<>();
    private List<CategoriaTactica> categoriasTactica = new ArrayList<>();

    public CategoriaBarco agregarCategoriaBarco(String nombre, int tamanio) throws IngresoInvalidoException {
        CategoriaBarco nuevo = new CategoriaBarco(nombre, tamanio);
        nuevo.validar();
        if (categoriasBarco.contains(nuevo))
            throw new IngresoInvalidoException("Ya existe la categoría de barco");
        categoriasBarco.add(nuevo);
        return nuevo;
    }

    public CategoriaTactica agregarCategoriaTactica(String nombre) throws IngresoInvalidoException {
        CategoriaTactica nuevo = new CategoriaTactica(nombre);
        nuevo.validar();
        if (categoriasTactica.contains(nuevo))
            throw new IngresoInvalidoException("Ya existe la categoría de táctica");
        categoriasTactica.add(nuevo);
        return nuevo;
    }

    // CU02 parte 1 (paso 2): tipos de barco para la tabla "Flota" del formulario.
    // Los devuelve SistemaCatalogos porque es quien tiene la lista (Experto).
    public List<CategoriaBarco> getCategoriasBarco() {
        return categoriasBarco;
    }

    // CU02 parte 1 (paso 2): tácticas para el desplegable "Táctica de juego".
    public List<CategoriaTactica> getCategoriasTactica() {
        return categoriasTactica;
    }

    // CU02 parte 1 (paso 3): la vista manda el nombre de la táctica y se necesita el objeto.
    // Igual que getBatalla: devuelve null si no existe (lo detecta luego FabricaTactica).
    public CategoriaTactica getCategoriaTactica(String nombre) {
        if (!Utilidad.contieneNulosOVacios(nombre, categoriasTactica)) {
            String nombreBuscado = nombre.trim();
            for (CategoriaTactica categoriaTactica : categoriasTactica) {
                if (categoriaTactica.getNombre().equalsIgnoreCase(nombreBuscado)) {
                    return categoriaTactica;
                }
            }
        }
        return null;
    }

    // CU02 parte 1 (paso 3): la vista manda el nombre del barco y se necesita el objeto.
    // Igual que getBatalla: devuelve null si no existe (lo detecta luego Barco.validar).
    public CategoriaBarco getCategoriaBarco(String nombre) {
        if (!Utilidad.contieneNulosOVacios(nombre, categoriasBarco)) {
            String nombreBuscado = nombre.trim();
            for (CategoriaBarco categoriaBarco : categoriasBarco) {
                if (categoriaBarco.getNombre().equalsIgnoreCase(nombreBuscado)) {
                    return categoriaBarco;
                }
            }
        }
        return null;
    }

}
