package com.unomas.model.state;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

/**
 * Estado que representa que un partido ya tiene los jugadores necesarios.
 * Patrón de diseño: State.
 */
public class PartidoArmado implements PartidoState {

    @Override
    public void onJugadorAgregado(Partido partido, Usuario usuario) {
        // No se pueden agregar más jugadores
    }

    @Override
    public void onTiempoComienzo(Partido partido) {
        partido.setEstado(new EnJuego());
    }

    @Override
    public void cancelar(Partido partido) {
        partido.setEstado(new Cancelado());
    }
}
