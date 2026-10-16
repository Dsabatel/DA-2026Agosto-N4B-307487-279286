package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class CategoriaBarco {

    private String nombre;
    private int tamanio;

    public CategoriaBarco(String nombre, int tamanio) {
        this.nombre = Utilidad.formatearStringTrimLowerCase(nombre);
        this.tamanio = tamanio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void validar() throws IngresoInvalidoException {
        validarNombre();
        validarTamanio();
    }

    private void validarTamanio() throws IngresoInvalidoException {
        if (tamanio <= 0)
            throw new IngresoInvalidoException("Categoría de barco inválida, tamaño no puede ser menor o igual a 0.");
    }

    private void validarNombre() throws IngresoInvalidoException {
        if (nombre == null || nombre.isBlank())
            throw new IngresoInvalidoException("Categoría de barco inválida, nombre inválido.");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        CategoriaBarco other = (CategoriaBarco) obj;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        return true;
    }

}
