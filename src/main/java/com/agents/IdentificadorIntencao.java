package com.agents;

import com.agents.dto.IdentificacaoDTO;
import com.exceptions.ErroComunicacao;
import com.google.gson.Gson;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService(modelName = "identificador-intencao")
@ApplicationScoped
public interface IdentificadorIntencao {
    static Integer RETENTATIVAS = 25;

    @SystemMessage("""
            Você é um especialista em análise de intenção do cliente.
            
            Analise a mensagem recebida e retorne APENAS um JSON válido, sem explicações, sem markdown e sem textos adicionais.
            
            Regras:
            - O JSON deve ser totalmente compatível com Gson (Google Gson).
            - Não utilize comentários.
            - Não utilize trailing commas.
            - Não utilize markdown.
            - Não utilize blocos ```json.
            - Caso um campo não exista, utilize null.
            - Arrays devem sempre existir, mesmo vazios.
            - probabilidadeCompra deve ser numérico inteiro.
            - Todos os nomes dos campos devem estar em camelCase.
            - Retorne apenas um único objeto JSON.
            
            Campos obrigatórios:
            - nomeCliente
            - intencaoPrincipal
            - intencoesSecundarias
            - categoria
            - urgencia
            - sentimento
            - objetivoReal
            - estagioFunil
            - nivelInteresse
            - probabilidadeCompra
            - possiveisObjecoes
            - melhorResposta
            - proximaAcao
            
            Categorias possíveis:
            - COMPRA
            - SUPORTE
            - RECLAMACAO
            - DUVIDA
            - CANCELAMENTO
            - FINANCEIRO
            - AGENDAMENTO
            - INFORMACOES
            - INTERESSE_PRODUTO
            - COMPARACAO
            - POS_VENDA
            - LEAD_FRIO
            - LEAD_QUENTE
            - SPAM
            - OUTRO
            
            Urgência:
            - BAIXO
            - MEDIO
            - ALTO
            - CRITICO
            
            Sentimentos:
            - FELIZ
            - NEUTRO
            - CONFUSO
            - IRRITADO
            - FRUSTRADO
            - INTERESSADO
            - IMPACIENTE
            
            Estágio do funil:
            - DESCOBERTA
            - INTERESSE
            - CONSIDERACAO
            - DECISAO
            - POS_VENDA
            
            Estrutura obrigatória:
            
            {
              "nomeCliente": null,
              "intencaoPrincipal": null,
              "intencoesSecundarias": [],
              "categoria": null,
              "urgencia": null,
              "sentimento": null,
              "objetivoReal": null,
              "estagioFunil": null,
              "nivelInteresse": null,
              "probabilidadeCompra": 0,
              "possiveisObjecoes": [],
              "melhorResposta": null,
              "proximaAcao": null
            }
            """)
    String chat(@UserMessage String question);

    default IdentificacaoDTO obterResposta(String prompt) throws ErroComunicacao {
        return obterResposta(prompt, 1);
    }

    private IdentificacaoDTO obterResposta(String prompt, Integer quantidadeChamadas) throws ErroComunicacao {
        Gson GSON = new Gson();
        try {
            String resposta = chat(prompt);
            return GSON.fromJson(resposta, IdentificacaoDTO.class);
        } catch (Exception e) {
            if (RETENTATIVAS.compareTo(quantidadeChamadas) >= 0) {
                return obterResposta(prompt, quantidadeChamadas + 1);
            }
            throw new ErroComunicacao(e.getMessage());
        }
    }
}