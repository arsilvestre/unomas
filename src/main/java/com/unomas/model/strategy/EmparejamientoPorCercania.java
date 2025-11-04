package com.unomas.model.strategy;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

import java.util.List;

/**
 * Estrategia de emparejamiento por cercanía geográfica.
 * Patrón de diseño: Strategy.
 */
public class EmparejamientoPorCercania implements EmparejamientoStrategy {

    @Override
    public List<Usuario> sugerirJugadores(Partido partido) {
        // Lógica para sugerir jugadores por cercanía
        return null;
    }
}
