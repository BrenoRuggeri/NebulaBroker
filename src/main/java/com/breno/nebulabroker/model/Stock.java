package com.breno.nebulabroker.model;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;

public class Stock {

    private final String symbol;
    private final String shortName;
    private final String longName;
    private final BigDecimal price;

    public Stock(String symbol, String shortName, String longName, BigDecimal price){

        if(symbol==null || symbol.isBlank()){
            throw new IllegalArgumentException("Obrigatório informar o código da ação");
        }

        if(price == null){
            throw new IllegalArgumentException("O preço não pode ser nulo");
        }

        if(price.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }

        this.symbol=symbol.trim().toUpperCase(Locale.ROOT);
        this.shortName=shortName;
        this.longName=longName;
        this.price=price;
    }


    public String getSymbol() {
        return symbol;
    }

    public String getShortName() {
        return shortName;
    }

    public String getLongName() {
        return longName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(!(o instanceof Stock outra)){
            return false;
        }
        return Objects.equals(symbol, outra.symbol);
    }

    @Override
    public int hashCode() {
        return symbol.hashCode();
    }

    @Override
    public String toString() {
        return String.format(Locale.of("pt", "BR"), "%s | %s | %s | R$ %,.2f",
                symbol, shortName, longName, price);
    }
}

