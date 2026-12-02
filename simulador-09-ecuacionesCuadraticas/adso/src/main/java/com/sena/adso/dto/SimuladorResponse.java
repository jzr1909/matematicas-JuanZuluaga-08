package com.sena.adso.dto;

import java.math.BigDecimal;

public class SimuladorResponse {

    private BigDecimal tiempoVuelo;
    private BigDecimal alturaMaxima;

    public SimuladorResponse() {
    }

    public SimuladorResponse(BigDecimal tiempoVuelo, BigDecimal alturaMaxima) {
        this.tiempoVuelo = tiempoVuelo;
        this.alturaMaxima = alturaMaxima;
    }

    public BigDecimal getTiempoVuelo() {
        return tiempoVuelo;
    }

    public void setTiempoVuelo(BigDecimal tiempoVuelo) {
        this.tiempoVuelo = tiempoVuelo;
    }

    public BigDecimal getAlturaMaxima() {
        return alturaMaxima;
    }

    public void setAlturaMaxima(BigDecimal alturaMaxima) {
        this.alturaMaxima = alturaMaxima;
    }
}