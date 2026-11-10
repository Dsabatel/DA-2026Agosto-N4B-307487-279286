package com.obligatorio.batallanaval.presentador;

import java.util.HashMap;
import java.util.Map;

public class ProveedorOrientaciones {
    private Map<String, OrientacionDespliegue> orientaciones = new HashMap<>();

    public OrientacionDespliegue getOrientacion(String lugar) {
        if (!orientaciones.containsKey(lugar)) {
            orientaciones.put(lugar, new OrientacionDespliegue());
        }
        return orientaciones.get(lugar);
    }
}
