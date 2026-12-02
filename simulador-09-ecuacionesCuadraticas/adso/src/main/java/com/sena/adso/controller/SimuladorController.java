package com.sena.adso.controller;

import com.sena.adso.dto.SimuladorRequest;
import com.sena.adso.dto.SimuladorResponse;
import com.sena.adso.service.SimuladorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/simulador")
public class SimuladorController {

    private final SimuladorService simuladorService;

    public SimuladorController(SimuladorService simuladorService) {
        this.simuladorService = simuladorService;
    }

    @PostMapping("/proyectil")
    public ResponseEntity<SimuladorResponse> simularProyectil(@RequestBody SimuladorRequest request) {
        SimuladorResponse respuesta = simuladorService.simularLanzamiento(request);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }
}
