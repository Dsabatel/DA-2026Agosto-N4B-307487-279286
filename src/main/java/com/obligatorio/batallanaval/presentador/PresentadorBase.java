package com.obligatorio.batallanaval.presentador;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.obligatorio.batallanaval.modelo.Batalla;
import com.obligatorio.batallanaval.modelo.Celda;
import com.obligatorio.batallanaval.modelo.NombreEstadoBatalla;
import com.obligatorio.batallanaval.modelo.excepcion.IngresoInvalidoException;
import com.obligatorio.batallanaval.presentador.dtos.InicializarDto;
import com.obligatorio.batallanaval.presentador.dtos.ValorDto;

public abstract class PresentadorBase {
    protected static final String AGUAS_PROPIAS = "mostrarAguasPropias";
    protected static final String AGUAS_ENEMIGAS = "mostrarAguasEnemigas";
    protected static final String ICONO_AGUA = "agua";
    protected static final String ICONO_IMPACTO = "impacto";
    protected static final String ICONO_BARCO = "barco";
    protected static final String URL_SALA_OPERACIONES = "/salaDeOperaciones.html";
    protected static final String URL_DESPLEGAR_FLOTA = "/desplegarFlota.html";
    protected static final String URL_LIBRAR_BATALLA = "/librarBatalla.html";
    private static final String ENDPOINT_ESCUCHADOR_AGUAS_HUMANO = "/clickEnAguasHumano";
    private static final String ENDPOINT_ESCUCHADOR_AGUAS_MAQUINA = "/clickEnAguasMaquina";

    protected Command redirigir(String urlDestino) {
        return new Command("redirigir", urlDestino);
    }

    protected String urlConLugar(String pagina, String lugar) {
        return pagina + "?lugar=" + URLEncoder.encode(lugar, StandardCharsets.UTF_8);
    }

    protected Commands volverASalaOperaciones() {
        return Commands.create(redirigir(URL_SALA_OPERACIONES));
    }

    protected String paginaDeBatalla(Batalla batalla) {
        return batalla.getEstadoBatalla() == NombreEstadoBatalla.PREPARACION
                ? URL_DESPLEGAR_FLOTA
                : URL_LIBRAR_BATALLA;
    }

    protected Commands redirigirABatalla(Batalla batalla) {
        return Commands.create(redirigir(urlConLugar(paginaDeBatalla(batalla), batalla.getLugar())));
    }

    protected Command inicializarTablero(Batalla batalla) {
        return new Command("inicializar",
                new InicializarDto(batalla.getAltoOceano(), batalla.getAnchoOceano(), ENDPOINT_ESCUCHADOR_AGUAS_HUMANO,
                        ENDPOINT_ESCUCHADOR_AGUAS_MAQUINA));
    }

    protected Command boton(String id, String leyenda) {
        return new Command(id, leyenda);
    }

    protected String etiquetaDeEstado(NombreEstadoBatalla estado) {
        switch (estado) {
            case PREPARACION:
                return "En preparación";
            case COMBATE:
                return "En combate";
            case GANADA:
                return "Ganada";
            default:
                return "Perdida";
        }
    }

    protected String claseDeEstado(NombreEstadoBatalla estado) {
        switch (estado) {
            case PREPARACION:
                return "status--neutral";
            case COMBATE:
                return "status--alerta";
            case GANADA:
                return "status--exito";
            default:
                return "status--peligro";
        }
    }

    protected Command titulo(String texto) {
        return new Command("titulo", texto);
    }

    protected Command leyendaDeAccion(String texto) {
        return new Command("leyendaDeAccion", texto);
    }

    protected Command lugarDeCombate(Batalla batalla) {
        return new Command("lugarDeCombate", batalla.getLugar());
    }

    protected void agregarComandosConValorDto(Commands comandos, List<Celda> celdas, String icono,
            String comando) throws IngresoInvalidoException {
        if (comandos == null || celdas == null || celdas.contains(null) || icono == null || comando == null) {
            throw new IngresoInvalidoException("Error al poblar los oceanos");
        }
        for (Celda celda : celdas) {
            ValorDto valor = new ValorDto(celda.getFila(), celda.getColumna(), icono);
            comandos.add(new Command(comando, valor));
        }
    }
}
