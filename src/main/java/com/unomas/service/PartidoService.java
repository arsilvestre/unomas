package com.unomas.service;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;
import org.springframework.stereotype.Service;

/**
 * Servicio para la gestión de partidos.
 */
@Service
public class PartidoService {

    /**
     * Crea un nuevo partido.
     * @param partido El partido a crear.
     * @return El partido creado.
     */
    public Partido crearPartido(Partido partido) {
        // Lógica para crear un partido
        return partido;
    }

    /**
     * Agrega un jugador a un partido.
     * @param partido El partido al que se agrega el jugador.
     * @param jugador El jugador a agregar.
     */
    public void agregarJugador(Partido partido, Usuario jugador) {
        partido.agregarJugador(jugador);
    }

    /**
     * Cancela un partido.
     * @param partido El partido a cancelar.
     */
    public void cancelarPartido(Partido partido) {
        // Lógica para cancelar un partido
    }
}
