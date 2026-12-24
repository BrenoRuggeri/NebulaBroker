package com.breno.nebulabroker.service;

import com.breno.nebulabroker.client.BrapiClient;
import com.breno.nebulabroker.model.Client;
import com.breno.nebulabroker.model.Stock;

import java.util.Locale;

public class BrokerService {

    private final BrapiClient brapi;

    public BrokerService(BrapiClient brapi){

        if(brapi == null){
            throw new IllegalArgumentException("O BrapiClient não pode ser nulo");
        }
        this.brapi=brapi;
    }

    public Stock quote(String symbol){
        if(symbol == null || symbol.isBlank()){
            throw new IllegalArgumentException("O código da ação não pode ser nulo");
        }
        return brapi.searchSymbol(symbol.trim().toUpperCase(Locale.ROOT));
    }

    public void buy(Client client, String symbol, int quantity){

        if(client == null){
            throw new IllegalArgumentException("O Cliente não pode ser nulo");
        }

        if(symbol == null || symbol.isBlank()){
            throw new IllegalArgumentException("O código da ação não pode ser nulo");
        }

        if(quantity <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que 0");
        }

        Stock stock = quote(symbol);
        client.getWallet().buy(stock,quantity);
    }

    public void sell(Client client, String symbol, int quantity){

        if(client == null){
            throw new IllegalArgumentException("O Cliente não pode ser nulo");
        }

        if(symbol == null || symbol.isBlank()){
            throw new IllegalArgumentException("O código da ação não pode ser nulo");
        }

        if(quantity <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que 0");
        }

        Stock stock = quote(symbol);
        client.getWallet().sell(stock,quantity);
    }
}
