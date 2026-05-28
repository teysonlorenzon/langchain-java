package com.services;

import com.agents.Guardiao;
import com.agents.IdentificadorIntencao;
import com.agents.dto.GuardiaoDTO;
import com.agents.dto.IdentificacaoDTO;
import com.exceptions.PromptMalicioso;
import com.services.dto.IaRespostaDTO;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;


@RequestScoped
@Slf4j
public class IaService {

    @Inject
    Guardiao guardiao;

    @Inject
    IdentificadorIntencao identificadorIntencao;


    public IaRespostaDTO teste(String prompt) {
        final GuardiaoDTO validacao = guardiao.obterResposta(prompt);
        if (!validacao.seguro()) {
            log.warn("Prompt malicioso injetado {}", validacao);
            throw new PromptMalicioso();
        }
        final IdentificacaoDTO intencao = identificadorIntencao.obterResposta(prompt);

        return new IaRespostaDTO(intencao);
    }

}
