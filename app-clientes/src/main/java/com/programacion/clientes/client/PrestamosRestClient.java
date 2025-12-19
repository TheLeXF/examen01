package com.programacion.clientes.client;


import com.programacion.clientes.dto.PrestamoDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;


import java.util.List;
@Path("/prestamos")
@RegisterRestClient(configKey = "prestamos-api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface PrestamosRestClient {

    @GET
    @Path("/cliente/{clienteId}")
    List<PrestamoDto> obtenerPrestamosPorCliente(@PathParam("clienteId") Integer clienteId);
}
