package com.exceptions.interceptor;

import com.exceptions.ErroComunicacao;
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
public class ErroComunicacaoInterceptor implements ExceptionMapper<ErroComunicacao> {
    @Override
    public Response toResponse(ErroComunicacao e) {
        log.error("Erro ao tentar obter resposta da IA", e);
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(new RetornoErrorDTO(e.getMensagem(), Response.Status.BAD_REQUEST.getStatusCode()).normalize()).build();
    }
}