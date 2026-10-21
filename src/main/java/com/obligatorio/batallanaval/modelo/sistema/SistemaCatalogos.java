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

    public List<CategoriaTactica> getCategoriasTactica() {
        return categoriasTactica;
    }

    public List<CategoriaBarco> getCategoriasBarco() {
        return categoriasBarco;
    }

    public CategoriaBarco getCategoriaBarco(CategoriaBarco categoriaBarco) {
        if (!Utilidad.contieneNulosOVacios(categoriaBarco, categoriasBarco)) {
            for (CategoriaBarco cb : categoriasBarco) {
                if (cb.equals(categoriaBarco)) {
                    return cb;
                }
            }
        }
        return null;
    }
}
