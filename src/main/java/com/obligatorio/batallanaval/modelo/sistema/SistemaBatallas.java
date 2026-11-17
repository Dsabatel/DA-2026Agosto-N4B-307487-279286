package com.obligatorio.batallanaval.modelo.sistema;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.CategoriaBarco;
import com.obligatorio.batallanaval.modelo.CategoriaTactica;
import com.obligatorio.batallanaval.modelo.EstrategiaDespliegue;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.observador.Observable;
import com.obligatorio.batallanaval.modelo.observador.Observador;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class SistemaBatallas implements Observador {

    private List<Batalla> batallas = new ArrayList<>();

    public Batalla getBatalla(String lugar) {
        if (lugar != null && !lugar.isBlank() && batallas != null && !batallas.contains(null) && !batallas.isEmpty()) {
            String lugarBuscado = lugar.trim();
            for (Batalla batalla : batallas) {
                if (batalla.getLugar().equalsIgnoreCase(lugarBuscado)) {
                    return batalla;
                }
            }
        }
        return null;
    }

    public List<Batalla> getBatallas() {
        return batallas;
    }

    public Batalla getBatallaEnPosicion(int posicion) throws IngresoInvalidoException {
        if (posicion < 0 || posicion >= batallas.size()) {
            throw new IngresoInvalidoException("La batalla seleccionada no existe");
        }
        return batallas.get(posicion);
    }

    public Batalla agregarBatalla(String lugar, CategoriaTactica categoriaTactica, int columnas, int filas,
            List<CategoriaBarco> categoriasBarcoFlota, EstrategiaDespliegue estrategiaDespliegueMaquina)
            throws IngresoInvalidoException {
        String lugarAsignado = resolverLugar(lugar);
        Batalla nueva = new Batalla(lugarAsignado, categoriaTactica, columnas, filas, categoriasBarcoFlota,
                estrategiaDespliegueMaquina);
        nueva.validar();
        batallas.add(nueva);
        Fachada.getInstancia().notificar(Fachada.Eventos.modificacionEnListaBatallasSistema);
        nueva.agregarObservador(this);
        return nueva;
    }

    private String resolverLugar(String lugar) throws IngresoInvalidoException {
        if (lugar == null || lugar.isBlank()) {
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
        return Utilidad.formatearNombre(lugarIngresado);
    }

    private String generarLugarAleatorio() {
        StringBuilder lugar = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            char letra = (char) ('A' + ThreadLocalRandom.current().nextInt(26));
            lugar.append(letra);
        }
        return lugar.toString();
    }

    public int contarBatallasEnEstado(NombreEstadoBatalla estado) {
        int total = 0;
        for (Batalla batalla : batallas) {
            if (batalla.getEstadoBatalla() == estado) {
                total++;
            }
        }
        return total;
    }

    public int exitoCampania() {
        int ganadas = contarBatallasEnEstado(NombreEstadoBatalla.GANADA);
        int finalizadas = ganadas + contarBatallasEnEstado(NombreEstadoBatalla.PERDIDA);

        if (finalizadas == 0) {
            return 0;
        }

        return (ganadas * 100) / finalizadas;
    }

    @Override
    public void actualizar(Object evento, Observable origen) throws IngresoInvalidoException {
        Fachada.getInstancia().notificar(Fachada.Eventos.modificacionEnListaBatallasSistema);
    }
}
