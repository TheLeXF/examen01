package com.programacion.prestamos.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="pagos")
@Getter @Setter
public class Pagos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="fecha_pago")
    private LocalDateTime fechaPago;

    @Column(name= "monto_pago")
    private BigDecimal montoPago;

    @ManyToOne
    @JoinColumn(name="prestamo_id")
    private Prestamos prestamos;

}
