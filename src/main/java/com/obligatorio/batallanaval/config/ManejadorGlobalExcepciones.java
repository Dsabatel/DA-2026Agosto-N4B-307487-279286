package com.obligatorio.batallanaval.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(IngresoInvalidoException.class)
    public ResponseEntity<String> manejarException(IngresoInvalidoException ex) {

        return ResponseEntity.status(299).body(ex.getMessage());
    }
}
