package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class CategoriaTactica {

    private String nombre;

    public CategoriaTactica(String nombre) {
        this.nombre = Utilidad.formatearNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void validar() throws IngresoInvalidoException {
        validarNombre();
    }

    private void validarNombre() throws IngresoInvalidoException {
        if (Utilidad.contieneNulosOVacios(nombre))
            throw new IngresoInvalidoException("Categoría de táctica inválida, nombre inválido.");
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        CategoriaTactica other = (CategoriaTactica) obj;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        return true;
    }

}
