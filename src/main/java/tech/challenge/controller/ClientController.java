package tech.challenge.controller;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import tech.challenge.entities.ClientEntity;
import tech.challenge.services.ClientService;

@Path("/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClientController {

    @Inject
    ClientService clientService;

    @POST
    @Transactional
    public Response saveClient(ClientEntity client) {
        clientService.saveClient(client);
        return Response.status(Response.Status.CREATED).entity(client).build();
    }

    @GET
    public Response getAllClients() {
        return Response.ok(clientService.getAllClients()).build();
    }
}
