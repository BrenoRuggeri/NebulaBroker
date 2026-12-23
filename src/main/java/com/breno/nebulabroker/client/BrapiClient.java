package com.breno.nebulabroker.client;

import com.breno.nebulabroker.dto.BrapiQuoteDTO;
import com.breno.nebulabroker.dto.BrapiResponseDTO;
import com.breno.nebulabroker.exception.BrapiException;
import com.breno.nebulabroker.model.Stock;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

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

    public Stock searchSymbol(String symbol) {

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
            return parseStock(response.body(), symbol);

        } catch (IOException e) {
            throw new BrapiException("Falha na conexão com a API", e);

        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            throw new BrapiException("Consulta interrompida: " + symbol, e);
        }
    }

    private Stock parseStock(String json, String symbol){

        try {
            Gson gson = new Gson();
            BrapiResponseDTO quoteResponse = gson.fromJson(json, BrapiResponseDTO.class);

            if(quoteResponse == null || quoteResponse.results() == null || quoteResponse.results().isEmpty()){
                throw new BrapiException("Ação não encontrada: " + symbol);
            }
            BrapiQuoteDTO quote = quoteResponse.results().get(0);

            if(quote.data() == null){
                throw new BrapiException("API encontrou a ação, porém não detalhou nome e preço: " + symbol);
            }

            return new Stock(quote.symbol(), quote.data().shortName(),quote.data().longName(),quote.data().regularMarketPrice());
        }catch (JsonSyntaxException e){
            throw  new BrapiException("Resposta inválida da API: " + symbol, e);
        }
    }
}
