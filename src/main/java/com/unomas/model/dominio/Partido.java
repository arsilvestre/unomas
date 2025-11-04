package com.unomas.model.dominio;

import com.unomas.model.state.PartidoState;
import com.unomas.model.state.NecesitamosJugadores;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un partido en el sistema.
 * Utiliza el patrón State para gestionar su ciclo de vida.
 */
public class Partido {
    private int id;
    private Deporte deporte;
    private List<Usuario> jugadores = new ArrayList<>();
    private PartidoState estado;

    public Partido() {
        this.estado = new NecesitamosJugadores();
    }

    /**
     * Agrega un jugador al partido.
     * @param u El usuario a agregar.
     */
    public void agregarJugador(Usuario u) {
        estado.onJugadorAgregado(this, u);
    }

    /**
     * Establece el estado del partido.
     * @param estado El nuevo estado del partido.
     */
    public void setEstado(PartidoState estado) {
        this.estado = estado;
        // Notificar a los observadores sobre el cambio de estado
    }

    public void setDeporte(Deporte deporte) {
        this.deporte = deporte;
    }

    public Deporte getDeporte() {
        return deporte;
    }

    public List<Usuario> getJugadores() {
        return jugadores;
    }
}
