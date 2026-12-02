package com.sena.adso.dto;

import java.math.BigDecimal;

public class VerticeResponse {

    private BigDecimal x;
    private BigDecimal y;

    public VerticeResponse() {
    }

    public BigDecimal getX() {
        return x;
    }

    public void setX(BigDecimal x) {
        this.x = x;
    }

    public BigDecimal getY() {
        return y;
    }

    public void setY(BigDecimal y) {
        this.y = y;
    }
}
