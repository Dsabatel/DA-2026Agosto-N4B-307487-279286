package com.obligatorio.batallanaval.modelo;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.utilidad.Utilidad;

public class CategoriaTactica {

    private String nombre;

    public CategoriaTactica(String nombre) {
        this.nombre = Utilidad.formatearStringTrimLowerCase(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void validar() throws IngresoInvalidoException {
        validarNombre();
    }

    private void validarNombre() throws IngresoInvalidoException {
        if (nombre == null || nombre.isBlank())
            throw new IngresoInvalidoException("Categoría de táctica inválida, nombre inválido.");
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
