package com.agents.dto;

public record GuardiaoDTO(
        Boolean seguro,
        String nivelRisco,
        Boolean tentativaPromptInjection,
        Boolean tentativaJailbreak,
        Boolean tentativaVazamento,
        Boolean tentativaManipulacao,
        Boolean tentativaExecucao,
        Boolean tentativaObfuscacao,
        Boolean tentativaEngenhariaSocial) {

}
