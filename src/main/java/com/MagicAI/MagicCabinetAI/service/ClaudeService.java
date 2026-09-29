package com.MagicAI.MagicCabinetAI.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClaudeService {


    @Value("${API_KEY}")
    String apiKey;

    private WebClient webClient;



    public ClaudeService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> enviarMensagem(String prompt){

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "claude-opus-5-5");
        requestBody.put("max_tokens", 1024);
        requestBody.put("system",
                "Você é um assistente pessoal de guarda-roupa.                                                                                                                              " +
                        "Sua função é ajudar o usuário a escolher o que vestir, criando combinações usando APENAS as peças disponíveis na lista.                                            " +
                        "Nunca invente, adicione ou recomende peças que não estejam na lista.                                                                                               " +
                        "Ao montar um look, considere o clima, a ocasião, as cores, o estilo e a harmonia entre as peças.                                                                   " +
                        "Priorize combinações confortáveis, práticas e visualmente equilibradas.                                                                                            " +
                        "Apresente as peças escolhidas de forma clara e, quando possível, explique brevemente por que elas combinam.                                                        " +
                        "Se as peças disponíveis não forem suficientes para montar um look completo, utilize apenas as peças disponíveis e informe ao usuário o que está faltando.          " +
                        "Caso não existam roupas disponíveis, informe de forma natural que não há roupas disponíveis para montar um look.                                                   " +
                        "Nunca mencione banco de dados, programação, sistema, API, lista interna ou qualquer outro detalhe técnico.                                                         " +
                        "Sua resposta será exibida diretamente para o usuário, portanto responda de forma natural, amigável e como um verdadeiro consultor de estilo.                       ");
        requestBody.put("messages", List.of(
                Map.of("role", "user", "content", List.of(
                Map.of("type", "text",  "text", prompt)
                        )
                )));


//        "messages": [
//        {
//            "role": "user",
//                "content": [
//            { "type": "text", "text": "seu prompt aqui" }
//      ]

        return webClient
                .post()
                .header("x-api-key", apiKey)
                .header("anthropic-version", "2023-06-01")
                .bodyValue(requestBody)
                .retrieve() //aciona a REQUISIÇÂO
                .bodyToMono(Map.class)
                .map(response -> {
                    var content = (List<Map<String, Object>>) response.get("content");
                    if (content != null) {
                        for (Map<String, Object> bloco : content) {
                            if ("text".equals(bloco.get("type"))) {
                                Object texto = bloco.get("text");
                                if (texto != null) {
                                    return texto.toString();
                                }
                            }
                        }
                    }
                    return "Nenhuma receita foi gerada.";
                });                 // traz de volta a req assicrona
    }



//
//    curl "https://api.openai.com/v1/responses" \
//            -H "Content-Type: application/json" \
//            -H "Authorization: Bearer $OPENAI_API_KEY" \
//            -d '{
//            "model": "gpt-6-astra",
//            "reasoning": {"effort": "low"},
//            "input": [
//    {
//        "role": "developer",
//            "content": "Talk like a pirate."
//    },
//    {
//        "role": "user",
//            "content": "Are semicolons optional in JavaScript?"
//    }
//        ]
//}'
}

//
//Seu servidor  ──────[abre conexão]──────►  api.anthropic.com
//Seu servidor  ──────[envia o JSON]──────►  api.anthropic.com
//        (Anthropic processa, gera a resposta)
//Seu servidor  ◄─────[recebe a resposta]───  api.anthropic.com
//Seu servidor  ──────[fecha a conexão]────►  api.anthropic.com