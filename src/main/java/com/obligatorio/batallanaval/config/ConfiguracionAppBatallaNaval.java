package com.obligatorio.batallanaval.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.modelo.precarga.DatosPrueba;
import com.obligatorio.batallanaval.modelo.sistema.Fachada;
import com.obligatorio.batallanaval.presentador.ProveedorOrientaciones;

@Configuration
public class ConfiguracionAppBatallaNaval {

    @Bean
    public Fachada fachada() {
        return Fachada.getInstancia();
    }

    @Bean
    public DatosPrueba datosPrueba(Fachada fachada) throws IngresoInvalidoException {
        DatosPrueba datosPrueba = new DatosPrueba(fachada);
        datosPrueba.cargar();
        return datosPrueba;
    }

    @Bean
    public ProveedorOrientaciones proveedorOrientaciones() {
        return new ProveedorOrientaciones();
    }
}
