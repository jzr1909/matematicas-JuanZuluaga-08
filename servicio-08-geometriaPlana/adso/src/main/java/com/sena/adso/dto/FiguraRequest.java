package com.sena.adso.dto;

import java.math.BigDecimal;

public class FiguraRequest {

    private String figura;
    private BigDecimal radio;
    private BigDecimal base;
    private BigDecimal altura;
    private BigDecimal ladoA;
    private BigDecimal ladoB;
    private BigDecimal ladoC;

    public FiguraRequest() {
    }

    public String getFigura() {
        return figura;
    }

    public void setFigura(String figura) {
        this.figura = figura;
    }

    public BigDecimal getRadio() {
        return radio;
    }

    public void setRadio(BigDecimal radio) {
        this.radio = radio;
    }

    public BigDecimal getLadoC() {
        return ladoC;
    }

    public void setLadoC(BigDecimal ladoC) {
        this.ladoC = ladoC;
    }

    public BigDecimal getLadoB() {
        return ladoB;
    }

    public void setLadoB(BigDecimal ladoB) {
        this.ladoB = ladoB;
    }

    public BigDecimal getLadoA() {
        return ladoA;
    }

    public void setLadoA(BigDecimal ladoA) {
        this.ladoA = ladoA;
    }

    public BigDecimal getAltura() {
        return altura;
    }

    public void setAltura(BigDecimal altura) {
        this.altura = altura;
    }

    public BigDecimal getBase() {
        return base;
    }

    public void setBase(BigDecimal base) {
        this.base = base;
    }
}
