package com.breno.nebulabroker.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Wallet {

    private BigDecimal balance;
    private final Map<String, Position> positions = new HashMap<>();

    public Wallet(BigDecimal balance){

        if(balance == null){
            throw new IllegalArgumentException("O saldo não pode ser nulo");
        }

        if(balance.compareTo(BigDecimal.ZERO)< 0){
            throw new IllegalArgumentException("O saldo não pode ser negativo");
        }
        this.balance = balance;
    }

    public void deposit(BigDecimal deposit){

        if(deposit == null){
            throw new IllegalArgumentException("É necessário informar o valor do deposito");
        }

        if(deposit.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("O valor do deposito deve ser maior que 0");
        }

        this.balance = this.balance.add(deposit);
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void buy(Stock stock, int quantity){
        if(stock == null){
            throw new IllegalArgumentException("O ativo não pode ser nulo");
        }

        if(quantity <= 0){
            throw new IllegalArgumentException("A quantidade tem que ser maior que 0");
        }

        BigDecimal totalCost = BigDecimal.valueOf(quantity).multiply(stock.getPrice());

        if(totalCost.compareTo(this.balance) > 0){
            throw new IllegalArgumentException("Saldo insuficiente para compra");
        }

        Position position = positions.get(stock.getSymbol());

        if(position == null){
            Position p = new Position(stock.getSymbol(),quantity,stock.getPrice());
            positions.put(stock.getSymbol(),p);
        }else{
            position.buy(quantity,stock.getPrice());
        }

        this.balance = this.balance.subtract(totalCost);
    }

    public void sell(Stock stock, int quantity){
        if(stock == null){
            throw new IllegalArgumentException("O ativo não pode ser nulo");
        }

        if(quantity <= 0){
            throw new IllegalArgumentException("A quantidade tem que ser maior que 0");
        }

        Position position = positions.get(stock.getSymbol());
        BigDecimal totalValue = BigDecimal.valueOf(quantity).multiply(stock.getPrice());

        if(position == null){
            throw new IllegalArgumentException("Você não possui esse ativo na sua carteira");
        }

        position.sell(quantity);
        if(position.getQuantity() == 0){
            positions.remove(stock.getSymbol());
        }

        this.balance = this.balance.add(totalValue);
    }

    public Map<String, Position> getPositions() {
        return Collections.unmodifiableMap(positions);
    }
}
