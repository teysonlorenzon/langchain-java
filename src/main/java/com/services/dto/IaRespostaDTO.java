package com.services.dto;

import com.agents.dto.IdentificacaoDTO;
import com.fasterxml.jackson.annotation.JsonInclude;

public record IaRespostaDTO(
        @JsonInclude(JsonInclude.Include.NON_NULL) IdentificacaoDTO intencao) {
}
