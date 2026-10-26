package com.obligatorio.batallanaval.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@Configuration
public class ConfiguracionAppBatallaNaval {

    @Bean
    public Fachada fachada() {
        return Fachada.getInstancia();
    }
}
