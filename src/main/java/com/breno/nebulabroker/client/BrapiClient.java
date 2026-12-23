package com.breno.nebulabroker.client;

import com.breno.nebulabroker.exception.BrapiException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BrapiClient {

    private final String token;

    public BrapiClient(String token){

        if(token == null || token.isBlank()){
            throw new IllegalArgumentException("ERRO: Obrigatório informar o TOKEN Brapi");
        }
        this.token = token;
    }

    public String searchSymbol(String symbol) {

        try{
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://brapi.dev/api/v2/stocks/quote?symbols=" + symbol))
                    .header("Authorization","Bearer " + token)
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() !=200){
                throw new BrapiException("Status " + response.statusCode() + ": " + response.body());
            }
            return response.body();

        } catch (IOException e) {
            throw new BrapiException("Falha na conexão com a API", e);

        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            throw new BrapiException("Consulta interrompida: " + symbol, e);
        }
    }
}
