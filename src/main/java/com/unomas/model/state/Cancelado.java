package com.unomas.model.state;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

/**
 * Estado que representa que un partido ha sido cancelado.
 * Patrón de diseño: State.
 */
public class Cancelado implements PartidoState {

    @Override
    public void onJugadorAgregado(Partido partido, Usuario usuario) {
        // No se pueden agregar jugadores a un partido cancelado
    }

    @Override
    public void onTiempoComienzo(Partido partido) {
        // No se puede iniciar un partido cancelado
    }

    @Override
    public void cancelar(Partido partido) {
        // El partido ya está cancelado
    }
}
