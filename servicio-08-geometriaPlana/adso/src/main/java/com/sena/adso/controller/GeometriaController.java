package com.sena.adso.controller;


import com.sena.adso.dto.AreaResponse;
import com.sena.adso.dto.FiguraRequest;
import com.sena.adso.dto.PerimetroResponse;
import com.sena.adso.service.GeometriaAreaService;
import com.sena.adso.service.GeometriaPerimetroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/geometria")
public class GeometriaController {

    private final GeometriaAreaService areaService;
    private final GeometriaPerimetroService perimetroService;

    public GeometriaController(GeometriaAreaService areaService, GeometriaPerimetroService perimetroService) {
        this.areaService = areaService;
        this.perimetroService = perimetroService;
    }

    @PostMapping("/area")
    public ResponseEntity<AreaResponse> calcularArea(@RequestBody FiguraRequest request) {
        AreaResponse response = areaService.calcularArea(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/perimetro")
    public ResponseEntity<PerimetroResponse> calcularPerimetro(@RequestBody FiguraRequest request) {
        PerimetroResponse response = perimetroService.calcularPerimetro(request);
        return ResponseEntity.ok(response);
    }


}
