package com.unomas.model.strategy;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

import java.util.List;

/**
 * Interfaz para las estrategias de emparejamiento.
 * Patrón de diseño: Strategy.
 */
public interface EmparejamientoStrategy {

    /**
     * Sugiere jugadores para un partido.
     * @param partido El partido para el que se sugieren jugadores.
     * @return Una lista de jugadores sugeridos.
     */
    List<Usuario> sugerirJugadores(Partido partido);
}
