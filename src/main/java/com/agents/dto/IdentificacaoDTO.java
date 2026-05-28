package com.agents.dto;

import java.util.List;

public record IdentificacaoDTO(
        String nomeCliente,
        String intencaoPrincipal,
        List<String> intencoesSecundarias,
        String categoria,
        String urgencia,
        String sentimento,
        String objetivoReal,
        String estagioFunil,
        String nivelInteresse,
        Integer probabilidadeCompra,
        List<String> possiveiObjecoes,
        String melhorResposta,
        String proximaAcao) {
}
