package com.breno.nebulabroker.model;

public class Client {

    private final String name;
    private final Wallet wallet;

    public Client(String name, Wallet wallet){

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("O nome do cliente não pode ser nulo");
        }

        if(wallet == null){
            throw new IllegalArgumentException("A carteira não pode ser nula");
        }

        this.name = name.trim();
        this.wallet = wallet;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public String getName() {
        return name;
    }
}
