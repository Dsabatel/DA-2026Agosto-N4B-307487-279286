package com.obligatorio.batallanaval.config;

import org.springframework.context.annotation.Configuration;

import com.obligatorio.batallanaval.modelo.sistema.Fachada;

@Configuration
public class ConfiguracionAppBatallaNaval {
    public Fachada fachada() {
        return Fachada.getInstancia();
    }
}
