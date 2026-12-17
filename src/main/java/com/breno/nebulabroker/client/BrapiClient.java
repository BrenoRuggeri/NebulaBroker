package com.breno.nebulabroker.client;

import com.breno.nebulabroker.exception.BrapiException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BrapiClient {

    private final String quote;
    private final String token;

    public BrapiClient(String quote, String token) {
        this.quote = quote;
        this.token = token;
    }

    public String buscarAção() {

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://brapi.dev/api/v2/stocks/quote?symbols=" + this.quote + "&token=" + this.token))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Valida se a API retornou erro (ex: Token inválido ou Ação inexistente)
            if (response.statusCode() != 200) {
                throw new BrapiException("Erro na API Brapi. Status HTTP: " + response.statusCode() + " - Resposta: " + response.body());
            }

            // Retorna o JSON de sucesso
            return response.body();

        } catch (IOException | InterruptedException e) {
            // Se a rede cair ou o Java interromper a chamada, lança sua exceção customizada
            throw new BrapiException("Falha de comunicação de rede ao buscar a ação: " + this.quote, e);
        }
    }
}
