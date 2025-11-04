package com.unomas.model.state;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

/**
 * Estado que representa que un partido necesita jugadores.
 * Patrón de diseño: State.
 */
public class NecesitamosJugadores implements PartidoState {

    @Override
    public void onJugadorAgregado(Partido partido, Usuario usuario) {
        // Lógica para agregar un jugador y cambiar de estado si es necesario
    }

    @Override
    public void onTiempoComienzo(Partido partido) {
        // No se puede iniciar un partido sin jugadores
    }

    @Override
    public void cancelar(Partido partido) {
        partido.setEstado(new Cancelado());
    }
}
