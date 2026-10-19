package com.obligatorio.batallanaval.utilidad;

public class Utilidad {
    public static String formatearStringTrimLowerCase(String string) {
        if (string == null || string.trim().isEmpty()) {
            return "";
        }
        String limpio = string.trim().toLowerCase();
        return limpio.substring(0, 1).toUpperCase() + limpio.substring(1);
    }
}
