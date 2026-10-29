let dialogo;

export function mostrarMensajeModal(mensaje, titulo = 'Error') {
  if (!dialogo) {
    dialogo = crearDialogo();
    document.body.append(dialogo);
  }

  dialogo.querySelector('[data-modal-titulo]').textContent = titulo;
  dialogo.querySelector('[data-modal-mensaje]').textContent = String(mensaje);

  if (!dialogo.open) {
    dialogo.showModal();
  }
}

function crearDialogo() {
  const dialogo = document.createElement('dialog');
  dialogo.className = 'mensaje-modal';
  dialogo.setAttribute('aria-labelledby', 'mensaje-modal-titulo');
  dialogo.setAttribute('aria-describedby', 'mensaje-modal-texto');

  const encabezado = document.createElement('h2');
  encabezado.id = 'mensaje-modal-titulo';
  encabezado.dataset.modalTitulo = '';

  const mensaje = document.createElement('p');
  mensaje.id = 'mensaje-modal-texto';
  mensaje.dataset.modalMensaje = '';

  const cerrar = document.createElement('button');
  cerrar.className = 'mensaje-modal__cerrar';
  cerrar.type = 'button';
  cerrar.textContent = 'Aceptar';
  cerrar.addEventListener('click', () => dialogo.close());

  dialogo.append(encabezado, mensaje, cerrar);
  return dialogo;
}
