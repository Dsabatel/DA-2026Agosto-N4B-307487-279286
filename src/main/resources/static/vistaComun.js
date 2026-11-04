import CommandDispatcher from '/CommandDispatcher.js';
import { mostrarMensajeModal } from '/mensajeModal.js';

export function crearVista(nombre, config = {}) {
  return CommandDispatcher.registerView(nombre, {
    ...config,
    onException: (mensaje) => mostrarMensajeModal(mensaje),
    onError: (status, texto) => {
      mostrarMensajeModal(texto || `Error de comunicación (${status}).`);
    },
  });
}

export function mostrarTexto(id, texto) {
  document.getElementById(id).textContent = texto;
}

export function establecerTitulo(titulo) {
  mostrarTexto('titulo', titulo);
  document.title = `${titulo} | Batalla Naval`;
}

export function irA(url) {
  window.location.assign(url);
}
