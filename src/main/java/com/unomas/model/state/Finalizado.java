package com.unomas.model.state;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

/**
 * Estado que representa que un partido ha finalizado.
 * Patrón de diseño: State.
 */
public class Finalizado implements PartidoState {

    @Override
    public void onJugadorAgregado(Partido partido, Usuario usuario) {
        // No se pueden agregar jugadores a un partido finalizado
    }

    @Override
    public void onTiempoComienzo(Partido partido) {
        // El partido ya ha finalizado
    }

    @Override
    public void cancelar(Partido partido) {
        // No se puede cancelar un partido finalizado
    }
}
