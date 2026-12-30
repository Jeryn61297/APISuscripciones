package com.inndata22.suscripciones.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SuscripcionResponse {
    private Integer idSuscripcion;
    private String codigo;
    private String titular;
    private BigDecimal precioMensual;
    private LocalDateTime fechaAlta;
    private Boolean activa;
}
