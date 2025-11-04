package com.unomas.model.state;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

/**
 * Estado que representa que un partido está en juego.
 * Patrón de diseño: State.
 */
public class EnJuego implements PartidoState {

    @Override
    public void onJugadorAgregado(Partido partido, Usuario usuario) {
        // No se pueden agregar jugadores mientras el partido está en juego
    }

    @Override
    public void onTiempoComienzo(Partido partido) {
        // El partido ya ha comenzado
    }

    @Override
    public void cancelar(Partido partido) {
        partido.setEstado(new Cancelado());
    }

    /**
     * Finaliza el partido.
     * @param partido El partido a finalizar.
     */
    public void finalizar(Partido partido) {
        partido.setEstado(new Finalizado());
    }
}
