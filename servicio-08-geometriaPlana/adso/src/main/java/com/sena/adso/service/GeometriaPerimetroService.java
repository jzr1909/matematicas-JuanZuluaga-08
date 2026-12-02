package com.sena.adso.service;


import com.sena.adso.dto.FiguraRequest;
import com.sena.adso.dto.PerimetroResponse;
import com.sena.adso.exception.GlobalExceptionHandler;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class GeometriaPerimetroService {

    private static final BigDecimal PI = new BigDecimal("3.14159265358979");
    private static final BigDecimal DOS = new BigDecimal("2");
    private static final int ESCALA_SALIDA = 2;

    public PerimetroResponse calcularPerimetro(FiguraRequest request) {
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
                resultado = DOS.multiply(PI).multiply(radio);
                break;
            case "RECTANGULO":
                BigDecimal base = validarMedidaPositiva(request.getBase(), "base");
                BigDecimal altura = validarMedidaPositiva(request.getAltura(), "altura");
                resultado = DOS.multiply(base.add(altura));
                break;
            case "TRIANGULO":
                BigDecimal ladoA = validarMedidaPositiva(request.getLadoA(), "ladoA");
                BigDecimal ladoB = validarMedidaPositiva(request.getLadoB(), "ladoB");
                BigDecimal ladoC = validarMedidaPositiva(request.getLadoC(), "ladoC");
                validarTrianguloPosible(ladoA, ladoB, ladoC);
                resultado = ladoA.add(ladoB).add(ladoC);
                break;
            default:
                throw new GlobalExceptionHandler.ErrorNegocioException(
                        "FIGURA_DESCONOCIDA",
                        "La figura '" + request.getFigura() + "' no es válida."
                );
        }

        BigDecimal perimetroRedondeado = resultado.setScale(ESCALA_SALIDA, RoundingMode.HALF_UP);
        PerimetroResponse response = new PerimetroResponse();
        response.setPerimetro(perimetroRedondeado);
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

    private void validarTrianguloPosible(BigDecimal ladoA, BigDecimal ladoB, BigDecimal ladoC) {
        boolean aMenorQueSuma = ladoA.compareTo(ladoB.add(ladoC)) < 0;
        boolean bMenorQueSuma = ladoB.compareTo(ladoA.add(ladoC)) < 0;
        boolean cMenorQueSuma = ladoC.compareTo(ladoA.add(ladoB)) < 0;

        if (!aMenorQueSuma || !bMenorQueSuma || !cMenorQueSuma) {
            throw new GlobalExceptionHandler.ErrorNegocioException(
                    "TRIANGULO_IMPOSIBLE",
                    "Los lados ingresados no cumplen la desigualdad triangular para formar un triángulo."
            );
        }
    }
}
