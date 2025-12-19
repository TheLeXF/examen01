package com.programacion.clientes.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class PagoDto {

    private Long id;
    private BigDecimal montoPago;
    private LocalDateTime fechaPago;
}
