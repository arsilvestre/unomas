package com.unomas.model.state;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

/**
 * Interfaz que define el estado de un partido.
 * Patrón de diseño: State.
 */
public interface PartidoState {

    /**
     * Maneja el evento de agregar un jugador al partido.
     * @param partido El partido al que se agrega el jugador.
     * @param usuario El jugador a agregar.
     */
    void onJugadorAgregado(Partido partido, Usuario usuario);

    /**
     * Maneja el evento de que ha llegado el tiempo de comienzo del partido.
     * @param partido El partido que comienza.
     */
    void onTiempoComienzo(Partido partido);

    /**
     * Cancela el partido.
     * @param partido El partido a cancelar.
     */
    void cancelar(Partido partido);
}
