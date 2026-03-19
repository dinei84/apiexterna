package com.apiexterna.estudo;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CepService {

    private final WebClient webClient;

    public CepService(WebClient.Builder builder){
        this.webClient = builder.baseUrl("https://viacep.com.br").build();
    }

    public CepResponse buscarCep(String cep){
        return this.webClient.get()
                .uri("/ws/{cep}/json", cep)
                .retrieve()
                .bodyToMono(CepResponse.class)
                .block();
    }

}
