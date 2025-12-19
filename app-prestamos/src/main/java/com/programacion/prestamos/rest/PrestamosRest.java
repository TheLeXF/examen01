package com.programacion.prestamos.rest;

import com.programacion.prestamos.dto.PrestamoDto;
import com.programacion.prestamos.service.PrestamoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamosRest {

    @Inject
    PrestamoService prestamoService;

    @GET
    @Path("/cliente/{clienteId}")
    public List<PrestamoDto> obtenerPrestamosPorCliente(@PathParam("clienteId") Long clienteId) {
        return prestamoService.obtenerPrestamosPorCliente(clienteId);
    }
}
