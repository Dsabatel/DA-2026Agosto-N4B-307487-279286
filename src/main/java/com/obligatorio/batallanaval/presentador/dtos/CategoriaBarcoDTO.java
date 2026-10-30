package com.obligatorio.batallanaval.presentador.dtos;

import com.obligatorio.batallanaval.modelo.CategoriaBarco;

// CU02 parte 1 (paso 2): datos de un tipo de barco para la tabla "Flota" del formulario.
// Se usa en lugar de CategoriaBarco para no mandar objetos del modelo a la vista.
public class CategoriaBarcoDTO {
    private String nombre;
    private int tamanio;

    // Copia solo lo que la vista necesita mostrar: nombre y tamaño.
    public CategoriaBarcoDTO(CategoriaBarco categoriaBarco) {
        this.nombre = categoriaBarco.getNombre();
        this.tamanio = categoriaBarco.getTamanio();
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }
}
