package com.MagicAI.MagicCabinetAI.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${URL_KEY}")
    private String urlKey;

    @Bean //este bean pode ser guardado e injeprompttado onde eu chamar
    public WebClient webClient (){
        return WebClient.builder()
                .baseUrl(urlKey)
                .build();
    }
}
