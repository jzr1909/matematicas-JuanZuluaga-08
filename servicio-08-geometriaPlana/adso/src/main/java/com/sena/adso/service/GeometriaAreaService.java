package com.sena.adso.service;


import com.sena.adso.dto.AreaResponse;
import com.sena.adso.dto.FiguraRequest;
import com.sena.adso.exception.GlobalExceptionHandler;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class GeometriaAreaService {


    private static final BigDecimal PI = new BigDecimal("3.14159265358979");
    private static final BigDecimal DOS = new BigDecimal("2");
    private static final int ESCALA_SALIDA = 2;

    public AreaResponse calcularArea(FiguraRequest request) {
        if (request == null || request.getFigura() == null || request.getFigura().isBlank()) {
            throw new GlobalExceptionHandler.ErrorNegocioException(
                    "SOLICITUD_INVALIDA",
                    "El campo 'figura' es obligatorio y no puede estar vacío."
            );
        }

        String figuraNormalizada = request.getFigura().trim().toUpperCase();
        BigDecimal resultado;

        switch (figuraNormalizada) {
            case "CIRCULO":
                BigDecimal radio = validarMedidaPositiva(request.getRadio(), "radio");
                resultado = PI.multiply(radio).multiply(radio);
                break;
            case "RECTANGULO":
                BigDecimal baseRectangulo = validarMedidaPositiva(request.getBase(), "base");
                BigDecimal alturaRectangulo = validarMedidaPositiva(request.getAltura(), "altura");
                resultado = baseRectangulo.multiply(alturaRectangulo);
                break;
            case "TRIANGULO":
                BigDecimal baseTriangulo = validarMedidaPositiva(request.getBase(), "base");
                BigDecimal alturaTriangulo = validarMedidaPositiva(request.getAltura(), "altura");
                resultado = baseTriangulo.multiply(alturaTriangulo).divide(DOS, 10, RoundingMode.HALF_UP);
                break;
            default:
                throw new GlobalExceptionHandler.ErrorNegocioException(
                        "FIGURA_DESCONOCIDA",
                        "La figura '" + request.getFigura() + "' no es válida."
                );
        }

        BigDecimal areaRedondeada = resultado.setScale(ESCALA_SALIDA, RoundingMode.HALF_UP);
        AreaResponse response = new AreaResponse();
        response.setArea(areaRedondeada);
        return response;
    }

    private BigDecimal validarMedidaPositiva(BigDecimal valor, String nombreCampo) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new GlobalExceptionHandler.ErrorNegocioException(
                    "MEDIDA_INVALIDA",
                    "La medida '" + nombreCampo + "' debe existir y ser mayor que cero."
            );
        }
        return valor;
    }
}
