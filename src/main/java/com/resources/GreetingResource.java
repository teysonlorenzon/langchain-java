package com.resources;

import com.services.IaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/chat")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class GreetingResource {
    @Inject
    IaService iaService;

    @GET
    public Response iaTeste(@QueryParam("mensagem") String mensagem) {
        return Response.ok(iaService.teste(mensagem)).build();
    }
}
