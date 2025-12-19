package com.programacion.prestamos.dto;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter@Setter
public class PagoDto {

    private Integer id;

    private LocalDateTime fechaPago;

    private BigDecimal montoPago;

}
