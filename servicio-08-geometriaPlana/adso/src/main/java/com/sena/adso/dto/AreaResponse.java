package com.sena.adso.dto;

import java.math.BigDecimal;

public class AreaResponse {

    private BigDecimal area;

    public AreaResponse() {
    }

    public AreaResponse(BigDecimal area) {
        this.area = area;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }
}
