package com.sena.adso.dto;

import java.math.BigDecimal;

public class PerimetroResponse {

    private BigDecimal perimetro;

    public PerimetroResponse() {
    }

    public PerimetroResponse(BigDecimal perimetro) {
        this.perimetro = perimetro;
    }

    public BigDecimal getPerimetro() {
        return perimetro;
    }

    public void setPerimetro(BigDecimal perimetro) {
        this.perimetro = perimetro;
    }
}
