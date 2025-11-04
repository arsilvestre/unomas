package com.unomas.controller;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;
import com.unomas.model.strategy.EmparejamientoStrategy;

import java.util.List;

/**
 * Controlador para el emparejamiento de jugadores.
 * Utiliza el patrón Strategy para seleccionar el algoritmo de emparejamiento.
 */
public class MatchmakingController {

    /**
     * Sugiere jugadores para un partido utilizando una estrategia de emparejamiento.
     * @param partido El partido para el cual se sugieren jugadores.
     * @param strategy La estrategia de emparejamiento a utilizar.
     * @return Una lista de jugadores sugeridos.
     */
    public List<Usuario> sugerirJugadores(Partido partido, EmparejamientoStrategy strategy) {
        // Lógica para sugerir jugadores
        return null;
    }
}
