package com.programacion.prestamos.service;

import com.programacion.prestamos.db.Pagos;
import com.programacion.prestamos.db.Prestamos;
import com.programacion.prestamos.dto.PagoDto;
import com.programacion.prestamos.dto.PrestamoDto;
import com.programacion.prestamos.repo.PagosRepository;
import com.programacion.prestamos.repo.PrestamosRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PrestamoService {


    @Inject
    PrestamosRepository prestamosRepository;

    @Inject
    PagosRepository pagosRepository;


    private List<PagoDto> mapPagos(List<Pagos> pagos) {
        List<PagoDto> lista = new ArrayList<>();

        for (Pagos pago : pagos) {
            PagoDto dto = new PagoDto();
            dto.setId(pago.getId());
            dto.setMontoPago(pago.getMontoPago());
            dto.setFechaPago(pago.getFechaPago());
            lista.add(dto);
        }

        return lista;
    }

    public List<PrestamoDto> obtenerPrestamosPorCliente(Long clienteId) {

        List<Prestamos> prestamos = prestamosRepository.findByClienteId(clienteId);
        List<PrestamoDto> resultado = new ArrayList<>();

        for (Prestamos p : prestamos) {

            List<Pagos> pagos = pagosRepository.findByPrestamoId(p.getId());

            BigDecimal totalPagado = pagos.stream()
                    .map(Pagos::getMontoPago)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            PrestamoDto dto = new PrestamoDto();
            dto.setId(p.getId());
            dto.setMontoTotal(p.getMontoTotal());
            dto.setTotalPagado(totalPagado);
            dto.setSaldo(p.getMontoTotal().subtract(totalPagado));
            dto.setPagos(mapPagos(pagos));

            resultado.add(dto);
        }

        return resultado;
    }

}
