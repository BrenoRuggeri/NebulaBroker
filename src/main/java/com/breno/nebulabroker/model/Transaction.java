package com.breno.nebulabroker.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Transaction {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final TransactionType type;
    private final String symbol;
    private final int quantity;
    private final BigDecimal price;
    private final LocalDateTime dateTime;

    public Transaction(TransactionType type, String symbol, int quantity, BigDecimal price){

        if(type == null){
            throw new IllegalArgumentException("O tipo não pode ser nulo");
        }

        if(symbol == null || symbol.isBlank()){
            throw new IllegalArgumentException("O código da ação não pode ser nulo");
        }

        if(quantity <=0){
            throw new IllegalArgumentException("A quantidade deve ser maior que 0");
        }

        if(price == null){
            throw new IllegalArgumentException("O preço não pode ser nulo");
        }

        if(price.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }

        this.type = type;
        this.symbol = symbol.trim().toUpperCase(Locale.ROOT);
        this.quantity = quantity;
        this.price = price;
        this.dateTime = LocalDateTime.now();
    }

    public TransactionType getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.valueOf(quantity).multiply(price);
        return total;
    }


    @Override
    public String toString() {
        return String.format(Locale.of("pt", "BR"), "%s | %s | %d %s | R$ %,.2f | Total: R$ %,.2f",
                dateTime.format(DATE_FORMAT), type, quantity, symbol, price, getTotal());
    }
}
