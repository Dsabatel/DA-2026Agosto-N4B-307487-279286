package com.obligatorio.batallanaval.modelo.sistema;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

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

    public List<CategoriaBarco> getCategoriasBarco() {
        return List.copyOf(categoriasBarco);
    }

    public List<CategoriaTactica> getCategoriasTactica() {
        return List.copyOf(categoriasTactica);
    }

    public List<CategoriaBarco> getCategoriasBarcoPorCantidad(Map<String, Integer> map)
            throws IngresoInvalidoException {
        List<CategoriaBarco> categoriasDeBarcos = new ArrayList<>();
        if (map == null || map.containsKey(null) || map.containsValue(null)) {
            return categoriasDeBarcos;
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String nombreCategoria = entry.getKey();
            Integer cantidad = entry.getValue();
            List<CategoriaBarco> cb = getCategoriaBarcoPorCantidad(nombreCategoria, cantidad);
            categoriasDeBarcos.addAll(cb);
        }
        return categoriasDeBarcos;
    }

    public List<CategoriaBarco> getCategoriaBarcoPorCantidad(String nombreCategoria, Integer cantidad)
            throws IngresoInvalidoException {
        List<CategoriaBarco> categoriaBarcos = new ArrayList<>();
        if (nombreCategoria == null || nombreCategoria.isBlank()) {
            return categoriaBarcos;
        }
        if (cantidad < 0) {
            throw new IngresoInvalidoException("La cantidad de barcos de una categoría no puede ser menor que cero");
        }
        for (CategoriaBarco categoriaBarco : categoriasBarco) {
            if (categoriaBarco.getNombre().equals(nombreCategoria)) {
                for (int index = 0; index < cantidad; index++) {
                    categoriaBarcos.add(categoriaBarco);
                }
            }
        }
        return categoriaBarcos;
    }

}
