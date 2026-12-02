package com.sena.adso.dto;

import java.math.BigDecimal;

public class EcuacionCuadraticaRequest {

    private BigDecimal a;
    private BigDecimal b;
    private BigDecimal c;

    public EcuacionCuadraticaRequest() {
    }

    public EcuacionCuadraticaRequest(BigDecimal a, BigDecimal b, BigDecimal c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public BigDecimal getA() {
        return a;
    }

    public void setA(BigDecimal a) {
        this.a = a;
    }

    public BigDecimal getB() {
        return b;
    }

    public void setB(BigDecimal b) {
        this.b = b;
    }

    public BigDecimal getC() {
        return c;
    }

    public void setC(BigDecimal c) {
        this.c = c;
    }
}
