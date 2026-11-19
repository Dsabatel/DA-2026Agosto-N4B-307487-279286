package com.obligatorio.batallanaval.presentador;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.DespliegueAleatorio;
import com.obligatorio.batallanaval.modelo.Flota;
import com.obligatorio.batallanaval.modelo.Oceano;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.dtos.BarcoCantidadesDto;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaBarcoDto;
import com.obligatorio.batallanaval.presentador.dtos.CategoriaTacticaDto;
import com.obligatorio.batallanaval.presentador.dtos.NuevaBatallaDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/nuevaBatalla")
public class PresentadorNuevaBatalla extends PresentadorBase {

    private Fachada fachada;

    public PresentadorNuevaBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciar")
    public Commands iniciar() {
        return Commands.create(categoriasTactica(),
                categoriasBarco(),
                titulo("Preparar una nueva batalla"),
                leyendaDeAccion(),
                maximoDeCeldas(),
                minimoDeCeldas(),
                maximoDeBarcosPorCategoria(),
                minimoDeBarcosPorCategoria(),
                boton("botonParaVolverASalaDeOperaciones",
                        "Volver a la sala de operaciones"),
                boton("botonParaContinuarADesplegar", "Continuar"));
    }

    @PostMapping("/desplegarFlota")
    public Commands desplegarFlota(@ModelAttribute NuevaBatallaDto datos, HttpSession sesion)
            throws IngresoInvalidoException {
        List<CategoriaTactica> categoriasTactica = fachada.getCategoriasTactica();
        validarDatos(datos, categoriasTactica);
        CategoriaTactica categoriaTactica = categoriasTactica.get(datos.getTactica());
        List<CategoriaBarco> categoriasBarco = fachada
                .getCategoriasBarcoPorCantidad(
                        cantidadesPorNombre(datos.getListaCantidades()));
        Batalla nuevaBatalla = fachada.agregarBatalla(
                datos.getLugar(),
                categoriaTactica,
                datos.getColumnas(),
                datos.getFilas(),
                categoriasBarco,
                new DespliegueAleatorio());
        if (nuevaBatalla == null) {
            throw new IngresoInvalidoException("No se pudo crear la batalla");
        }
        sesion.setAttribute(BATALLA_EN_SESION, nuevaBatalla);
        return redirigir(URL_DESPLEGAR_FLOTA);
    }

    @PostMapping("/finalizar")
    public void finalizar() {
    }

    // ============================== Command ================================

    private Command minimoDeBarcosPorCategoria() {
        return new Command("minimoDeBarcosPorCategoria", Flota.MINIMA_CANTIDAD_BARCOS_POR_CATEGORIA);
    }

    private Command maximoDeBarcosPorCategoria() {
        return new Command("maximoDeBarcosPorCategoria", Flota.MAXIMA_CANTIDAD_BARCOS_POR_CATEGORIA);
    }

    private Command minimoDeCeldas() {
        return new Command("minimoDeCeldas", Oceano.MINIMO_CELDAS);
    }

    private Command maximoDeCeldas() {
        return new Command("maximoDeCeldas", Oceano.MAXIMO_CELDAS);
    }

    private Command leyendaDeAccion() {
        return leyendaDeAccion("Ingrese una cantidad entre " + Flota.MINIMA_CANTIDAD_BARCOS_POR_CATEGORIA
                + " y " + Flota.MAXIMA_CANTIDAD_BARCOS_POR_CATEGORIA + " para cada tipo de barco");
    }

    private Command categoriasBarco() {
        List<CategoriaBarco> categorias = fachada.getCategoriasBarco();
        return new Command(
                "categoriasBarco",
                CategoriaBarcoDto.categoriaBarcoAlistaDtos(categorias));
    }

    private Command categoriasTactica() {
        List<CategoriaTactica> categorias = fachada.getCategoriasTactica();
        return new Command(
                "categoriasTactica",
                CategoriaTacticaDto.listaDtos(categorias));
    }

    // --------------------- Métodos accesorios ------------------------

    private Map<String, Integer> cantidadesPorNombre(List<BarcoCantidadesDto> listaCantidades) {
        if (listaCantidades == null) {
            return new HashMap<>();
        }
        Map<String, Integer> map = new HashMap<>();
        for (BarcoCantidadesDto barcoCantidad : listaCantidades) {
            if (barcoCantidad == null) {
                return new HashMap<>();
            }
            String nombre = barcoCantidad.getNombre();
            int cantidad = barcoCantidad.getCantidad();
            if (map.containsKey(nombre)) {
                map.put(nombre, map.get(nombre) + cantidad);
            } else {
                map.put(nombre, cantidad);
            }
        }
        return map;
    }

    private void validarDatos(NuevaBatallaDto datos, List<CategoriaTactica> ct) throws IngresoInvalidoException {
        validarTactica(datos.getTactica(), ct);
        validarDimensiones(datos.getColumnas(), datos.getFilas());
    }

    private void validarDimensiones(Integer columnas, Integer filas) throws IngresoInvalidoException {
        if (columnas == null) {
            throw new IngresoInvalidoException(
                    "Debe indicar la cantidad de celdas horizontales");
        }

        if (filas == null) {
            throw new IngresoInvalidoException(
                    "Debe indicar la cantidad de celdas verticales");
        }
    }

    private void validarTactica(int tactica, List<CategoriaTactica> ct) throws IngresoInvalidoException {
        if (tactica < 0 || tactica >= ct.size()) {
            throw new IngresoInvalidoException("Táctica inválida");
        }
    }
}
