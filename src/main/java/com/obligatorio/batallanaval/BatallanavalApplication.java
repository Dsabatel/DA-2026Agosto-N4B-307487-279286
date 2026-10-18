package com.obligatorio.batallanaval;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.precarga.DatosPrueba;

@SpringBootApplication
public class BatallanavalApplication {

	public static void main(String[] args) {
		try {
			DatosPrueba.cargar();
		} catch (IngresoInvalidoException e) {
			System.out.println("Error de ingreso de datos: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error desconocido:" + e.getMessage());
			e.printStackTrace();
		}
		// SpringApplication.run(BatallanavalApplication.class, args);

	}
}
