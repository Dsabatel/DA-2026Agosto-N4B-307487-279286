package com.obligatorio.batallanaval.modelo.sistema;

import java.util.List;
import java.util.Map;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.EstrategiaDespliegue;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.observador.Observable;

public class Fachada extends Observable {

    public enum Eventos {
        modificacionEnListaBatallasSistema
    };

    private SistemaCatalogos sCatalogos = new SistemaCatalogos();
    private SistemaBatallas sBatalla = new SistemaBatallas();

    private static Fachada instancia;

    private Fachada() {
    }

    public static Fachada getInstancia() {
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

    public Batalla agregarBatalla(String lugar, CategoriaTactica categoriaTactica, int columnas, int filas,
            List<CategoriaBarco> categoriasBarcoFlota, EstrategiaDespliegue estrategiaDespliegueMaquina)
            throws IngresoInvalidoException {
        return sBatalla.agregarBatalla(lugar, categoriaTactica, columnas, filas, categoriasBarcoFlota,
                estrategiaDespliegueMaquina);
    }

    public int contarBatallasEnEstado(NombreEstadoBatalla estado) {
        return sBatalla.contarBatallasEnEstado(estado);
    }

    public int exitoCampania() {
        return sBatalla.exitoCampania();
    }

    public List<Batalla> getBatallas() {
        return sBatalla.getBatallas();
    }

    public Batalla getBatallaEnPosicion(int posicion) throws IngresoInvalidoException {
        return sBatalla.getBatallaEnPosicion(posicion);
    }

    public List<CategoriaBarco> getCategoriasBarco() {
        return sCatalogos.getCategoriasBarco();
    }

    public List<CategoriaTactica> getCategoriasTactica() {
        return sCatalogos.getCategoriasTactica();
    }

    public List<CategoriaBarco> getCategoriasBarcoPorCantidad(Map<String, Integer> map)
            throws IngresoInvalidoException {
        return sCatalogos.getCategoriasBarcoPorCantidad(map);
    }
}
