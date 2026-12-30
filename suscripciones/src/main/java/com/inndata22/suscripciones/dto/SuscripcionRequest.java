package com.inndata22.suscripciones.dto;
//En esta clase se reciben los datos enviados mediante una peticion POST

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor //constructor sin parametros
@AllArgsConstructor // constructor con parametros
@Data //getters y setters
public class SuscripcionRequest {
    @NotBlank(message = "El codigo es obligatorio")
    @Size(max = 50, message = "El codigo no debe superar 50 caracteres")
    private String codigo;

    @NotBlank(message = "El titular es obligatorio")
    @Size(max = 150, message = "El titular no debe superar los 150 caracteres")
    private String titular;

    @NotNull(message = "El precio mensual es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
    private BigDecimal precioMensual;

    @NotNull(message = "El estado de la suscripcion es obligatorio")
    private Boolean activa;
}
