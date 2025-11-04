package com.unomas.controller;

import com.unomas.model.dominio.Partido;
import com.unomas.service.PartidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/partidos")
public class PartidoController {

    @Autowired
    private PartidoService partidoService;

    @PostMapping
    public Partido crearPartido(@RequestBody Partido partido) {
        return partidoService.crearPartido(partido);
    }

    // Otros endpoints para la gestión de partidos
}
