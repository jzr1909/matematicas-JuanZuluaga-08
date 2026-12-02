package com.sena.adso.dto;

import java.math.BigDecimal;
import java.util.List;

public class RaicesResponse {

    private String tipo;
    private List<BigDecimal> raices;

    public RaicesResponse() {
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<BigDecimal> getRaices() {
        return raices;
    }

    public void setRaices(List<BigDecimal> raices) {
        this.raices = raices;
    }
}
