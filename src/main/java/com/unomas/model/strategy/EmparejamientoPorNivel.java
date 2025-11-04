package com.unomas.model.strategy;

import com.unomas.model.dominio.Partido;
import com.unomas.model.dominio.Usuario;

import java.util.List;

/**
 * Estrategia de emparejamiento por nivel de habilidad.
 * Patrón de diseño: Strategy.
 */
public class EmparejamientoPorNivel implements EmparejamientoStrategy {

    @Override
    public List<Usuario> sugerirJugadores(Partido partido) {
        // Lógica para sugerir jugadores por nivel de habilidad
        return null;
    }
}
