package com.exceptions.interceptor;

import com.exceptions.PromptMalicioso;
import com.exceptions.interceptor.dto.RetornoErrorDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Provider
@Produces(MediaType.APPLICATION_JSON)
public class PromptMaliciosoInterceptor implements ExceptionMapper<PromptMalicioso> {
    @Override
    public Response toResponse(PromptMalicioso e) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(new RetornoErrorDTO("Você está tentando injetar prompts maliciosos, não foi possível completar a requisição.", Response.Status.BAD_REQUEST.getStatusCode()).normalize()).build();
    }
}