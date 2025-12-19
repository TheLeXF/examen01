package com.programacion.clientes.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class PrestamoDto {

    private Long id;
    private BigDecimal montoTotal;
    private BigDecimal totalPagado;
    private BigDecimal saldo;
    private List<PagoDto> pagos;
}
