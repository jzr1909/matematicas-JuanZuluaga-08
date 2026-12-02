package com.sena.adso.dto;

import java.math.BigDecimal;

public class SimuladorRequest {

    private BigDecimal velocidadInicial;
    private BigDecimal alturaInicial;

    public SimuladorRequest() {
    }

    public BigDecimal getVelocidadInicial() {
        return velocidadInicial;
    }

    public void setVelocidadInicial(BigDecimal velocidadInicial) {
        this.velocidadInicial = velocidadInicial;
    }

    public BigDecimal getAlturaInicial() {
        return alturaInicial;
    }

    public void setAlturaInicial(BigDecimal alturaInicial) {
        this.alturaInicial = alturaInicial;
    }
}
