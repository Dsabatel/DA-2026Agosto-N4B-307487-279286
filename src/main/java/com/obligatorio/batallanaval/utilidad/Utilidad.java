package com.obligatorio.batallanaval.utilidad;

public class Utilidad {
    public static String formatearNombre(String string) {
        if (string == null || string.trim().isEmpty()) {
            return "";
        }
        String limpio = string.trim().toLowerCase();
        return limpio.substring(0, 1).toUpperCase() + limpio.substring(1);
    }

    public static boolean contieneNulosOVacios(Object... datos) {
        if (datos == null)
            return true; // Si el arreglo general es nulo, sí contiene un nulo

        for (Object dato : datos) {
            if (dato == null) {
                return true; // Encontró un nulo
            }

            // SI ES UNA LISTA: Evaluamos si alguno de sus elementos internos falla
            if (dato instanceof java.util.Collection<?>) {
                for (Object elemento : (java.util.Collection<?>) dato) {
                    if (esElementoNuloOVacio(elemento)) {
                        return true;
                    }
                }
            } else {
                // SI ES UN OBJETO COMÚN
                if (esElementoNuloOVacio(dato)) {
                    return true;
                }
            }
        }
        return false; // Si revisó todo y no encontró fallos, NO contiene nulos ni vacíos
    }

    // Método auxiliar invertido
    private static boolean esElementoNuloOVacio(Object elemento) {
        if (elemento == null)
            return true;
        if (elemento instanceof String && ((String) elemento).isBlank()) {
            return true;
        }
        return false;
    }

}
