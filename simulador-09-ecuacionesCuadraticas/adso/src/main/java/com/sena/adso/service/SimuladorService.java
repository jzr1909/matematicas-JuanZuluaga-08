package com.sena.adso.service;

import com.sena.adso.client.CuadraticaProveedorClient;
import com.sena.adso.dto.RaicesResponse;
import com.sena.adso.dto.SimuladorRequest;
import com.sena.adso.dto.SimuladorResponse;
import com.sena.adso.dto.VerticeResponse;
import com.sena.adso.exception.SolicitudInvalidaException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SimuladorService {

    private final CuadraticaProveedorClient proveedorClient;

    public SimuladorService(CuadraticaProveedorClient proveedorClient) {
        this.proveedorClient = proveedorClient;
    }

    public SimuladorResponse simularLanzamiento(SimuladorRequest request) {
        validarSolicitud(request);

        BigDecimal velocidadInicial = request.getVelocidadInicial();
        BigDecimal alturaInicial = request.getAlturaInicial();

        RaicesResponse raicesResponse = proveedorClient.consultarRaices(velocidadInicial, alturaInicial);
        BigDecimal tiempoVuelo = extraerRaizMayor(raicesResponse);

        VerticeResponse verticeResponse = proveedorClient.consultarVertice(velocidadInicial, alturaInicial);
        BigDecimal alturaMaxima = extraerAlturaMaxima(verticeResponse);

        return new SimuladorResponse(tiempoVuelo, alturaMaxima);
    }

    private void validarSolicitud(SimuladorRequest request) {
        if (request == null) {
            throw new SolicitudInvalidaException("La solicitud no puede estar vacia");
        }

        BigDecimal velocidadInicial = request.getVelocidadInicial();
        BigDecimal alturaInicial = request.getAlturaInicial();

        if (velocidadInicial == null || velocidadInicial.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SolicitudInvalidaException("La velocidad inicial debe ser mayor que 0");
        }

        if (alturaInicial == null || alturaInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new SolicitudInvalidaException("La altura inicial debe ser mayor o igual que 0");
        }
    }

    private BigDecimal extraerRaizMayor(RaicesResponse raicesResponse) {
        if (raicesResponse == null) {
            throw new SolicitudInvalidaException("El servicio de matematicas no devolvio datos de raices");
        }

        List<BigDecimal> raices = raicesResponse.getRaices();
        if (raices == null || raices.isEmpty()) {
            throw new SolicitudInvalidaException("El servicio de matematicas no devolvio raices");
        }

        BigDecimal mayor = null;
        for (BigDecimal raiz : raices) {
            if (raiz != null && (mayor == null || raiz.compareTo(mayor) > 0)) {
                mayor = raiz;
            }
        }

        if (mayor == null) {
            throw new SolicitudInvalidaException("Las raices devueltas por el servicio de matematicas no son validas");
        }

        return mayor;
    }

    private BigDecimal extraerAlturaMaxima(VerticeResponse verticeResponse) {
        if (verticeResponse == null || verticeResponse.getY() == null) {
            throw new SolicitudInvalidaException("El servicio de matematicas no devolvio la coordenada y del vertice");
        }
        return verticeResponse.getY();
    }
}
