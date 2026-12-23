package com.breno.nebulabroker.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

public class Position {

    private final String symbol;
    private int quantity;
    private BigDecimal averagePrice;

    public Position(String symbol, int quantity, BigDecimal averagePrice){

        if(symbol==null || symbol.isBlank()){
            throw new IllegalArgumentException("Obrigatório informar o código da ação");
        }

        if(quantity <= 0 ){
            throw new IllegalArgumentException("A quantidade deve ser maior que 0");
        }

        if(averagePrice == null){
            throw new IllegalArgumentException("O preço não pode ser nulo");
        }

        if(averagePrice.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }

        this.symbol=symbol.trim().toUpperCase(Locale.ROOT);
        this.quantity=quantity;
        this.averagePrice=averagePrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getAveragePrice() {
        return averagePrice;
    }

    public void buy(int quantity, BigDecimal averagePrice){

        if(quantity <= 0){
            throw new IllegalArgumentException("A quantidade tem que ser maior que 0");
        }

        if(averagePrice == null){
            throw new IllegalArgumentException("O preço não pode ser nulo");
        }

        if(averagePrice.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }

        BigDecimal newCost = BigDecimal.valueOf(quantity).multiply(averagePrice);
        BigDecimal currentCost = BigDecimal.valueOf(this.quantity).multiply(this.averagePrice);
        int totalQuantity = quantity + this.quantity;
        this.averagePrice = newCost.add(currentCost).divide(BigDecimal.valueOf(totalQuantity),4, RoundingMode.HALF_UP);
        this.quantity = totalQuantity;
    }

    public void sell(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("A quantidade tem que ser maior que 0");
        }

        if(quantity > this.quantity){
            throw new IllegalArgumentException("Erro: Quantidade digitada maior que a quantidade de ações que você possui");
        }

        this.quantity = this.quantity - quantity;
    }

    @Override
    public String toString() {
        return String.format(Locale.of("pt", "BR"), "%s | %d ações | Preço médio: R$ %,.2f",
                symbol, quantity, averagePrice);
    }
}
