import CommandDispatcher from "/CommandDispatcher.js";
import BattleShipBoard from "/BattleShipBoard.js";
import { mostrarMensajeModal } from "/mensajeModal.js";
import SSECommandDispatcher from "/SSECommandDispatcher.js";

const ANCHO_MAXIMO_TABLERO = 720;
const ALTO_MAXIMO_TABLERO = 420;
const PROPORCION_MAXIMA_ALTO_VENTANA = 0.6;

function anchoContenido(elemento) {
  const estilo = getComputedStyle(elemento);
  return (
    elemento.clientWidth -
    parseFloat(estilo.paddingLeft) -
    parseFloat(estilo.paddingRight)
  );
}

function crearOpcionesTablero(contenedorPadre) {
  return {
    tamanoFuente: 13,
    tamanoIcono: 23,
    get anchoMaximo() {
      return Math.min(ANCHO_MAXIMO_TABLERO, anchoContenido(contenedorPadre));
    },
    get altoMaximo() {
      return Math.min(
        ALTO_MAXIMO_TABLERO,
        window.innerHeight * PROPORCION_MAXIMA_ALTO_VENTANA,
      );
    },
  };
}

export function crearTablero(idContenedor, enviar) {
  const contenedor = document.getElementById(idContenedor);
  const dispatcherDelTablero = {
    mapFunctions: (...argumentos) =>
      CommandDispatcher.mapFunctions(...argumentos),
    submit: enviar,
  };
  const tablero = new BattleShipBoard(
    contenedor,
    dispatcherDelTablero,
    crearOpcionesTablero(contenedor.parentElement),
  );
  // El tamaño del tablero no cambia al redimensionar la ventana, así que hay que pedir el recálculo.
  window.addEventListener("resize", () => tablero._recalcularLayout());
  return tablero;
}

export function crearVista(nombre, config = {}) {
  const view = CommandDispatcher.registerView(nombre, {
    ...config,
    onException: (mensaje) => mostrarMensajeModal(mensaje),
    onError: (status, texto) => {
      mostrarMensajeModal(texto || `Error de comunicación (${status}).`);
    },
  });
  view._urlCierreOriginal = config.urlCierre;
  return view;
}

export function inicializarVista(view, endpoint, datos = {}) {
  const reinicializar = () => {
    view.urlCierre = view._urlCierreOriginal;
    CommandDispatcher.startView(view);
    return CommandDispatcher.submit(endpoint, datos).then(() => {
      view._conexionSSE = conectarSSE("/sse/registrarSSE");
    });
  };

  reinicializar();

  window.addEventListener("pageshow", (evento) => {
    if (evento.persisted) {
      if (view._conexionSSE) view._conexionSSE.disconnect();
      reinicializar();
    }
  });
}

export function mostrarTexto(id, texto) {
  document.getElementById(id).textContent = texto;
}

export function establecerTitulo(titulo) {
  mostrarTexto("titulo", titulo);
  document.title = `${titulo} | Batalla Naval`;
}

export function irA(url) {
  window.location.assign(url);
}

export function conectarSSE(url) {
  return new SSECommandDispatcher(url, CommandDispatcher, () => {
    mostrarMensajeModal(
      "Se perdió la conexión con el servidor.",
      "Conexión perdida",
    );
  });
}
