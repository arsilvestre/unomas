package com.unomas.model.dominio;

import com.unomas.model.strategy.EmparejamientoStrategy;
import java.util.List;

/**
 * Servicio de emparejamiento que utiliza una estrategia para sugerir jugadores.
 * Patrón de diseño: Strategy.
 */
public class MatchmakingService {
    private EmparejamientoStrategy strategy;

    /**
     * Establece la estrategia de emparejamiento a utilizar.
     * @param strategy La estrategia a utilizar.
     */
    public void setStrategy(EmparejamientoStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Sugiere jugadores para un partido utilizando la estrategia actual.
     * @param partido El partido para el que se sugieren jugadores.
     * @return Una lista de usuarios sugeridos.
     */
    public List<Usuario> sugerir(Partido partido) {
        return strategy.sugerirJugadores(partido);
    }
}
