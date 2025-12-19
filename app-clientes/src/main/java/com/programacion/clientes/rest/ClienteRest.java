package com.programacion.clientes.rest;

import com.programacion.clientes.client.PrestamosRestClient;
import com.programacion.clientes.db.Clientes;
import com.programacion.clientes.dto.PrestamoDto;
import com.programacion.clientes.repo.ClientesRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteRest {

    @Inject
    ClientesRepository clientesRepository;

    @Inject
    @RestClient
    PrestamosRestClient prestamosRestClient;

    @GET
    @Path("/{clienteId}/prestamos")
    public Map<String, Object> consultarPrestamosPorClienteId(@PathParam("clienteId") Integer clienteId) {

        Clientes cliente = clientesRepository.findByIdOptional(clienteId)
                .orElseThrow(() ->
                        new WebApplicationException("Cliente no encontrado", 404)
                );

        List<PrestamoDto> prestamos =
                prestamosRestClient.obtenerPrestamosPorCliente(clienteId);

        BigDecimal montoTotal = prestamos.stream()
                .map(PrestamoDto::getMontoTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> response = new HashMap<>();
        response.put("cliente", cliente);
        response.put("prestamos", prestamos);
        response.put("montoTotalPrestamos", montoTotal);

        return response;
    }
}
