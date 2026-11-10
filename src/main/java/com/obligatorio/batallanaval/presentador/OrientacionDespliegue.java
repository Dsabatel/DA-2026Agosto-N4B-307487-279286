package com.obligatorio.batallanaval.presentador;

import com.obligatorio.batallanaval.modelo.Orientacion;
import com.obligatorio.batallanaval.modelo.observador.Observable;

public class OrientacionDespliegue extends Observable {
    public enum Eventos {
        cambioOrientacion
    }

    private Orientacion orientacion = Orientacion.HORIZONTAL;

    public Orientacion getOrientacion() {
        return orientacion;
    }

    public void cambiar(Orientacion nueva) {
        if (orientacion != nueva) {
            orientacion = nueva;
            notificar(Eventos.cambioOrientacion);
        }
    }
}
