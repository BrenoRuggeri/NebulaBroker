package com.breno.nebulabroker;

import com.breno.nebulabroker.client.BrapiClient;
import com.breno.nebulabroker.model.Position;
import com.breno.nebulabroker.model.Stock;
import com.breno.nebulabroker.model.Transaction;
import com.breno.nebulabroker.model.Wallet;
import io.github.cdimascio.dotenv.Dotenv;

import java.math.BigDecimal;
import java.util.Locale;

public class Main {

    private static final BigDecimal INITIAL_BALANCE = new BigDecimal("10000");

    static void main() {

        String token = Dotenv.load().get("BRAPI_TOKEN");
        BrapiClient client = new BrapiClient(token);
        Wallet wallet = new Wallet(INITIAL_BALANCE);

        Stock stock = client.searchSymbol("ITUB4");
        System.out.println("Cotação: " + stock);

        wallet.buy(stock, 10);
        printWallet("Após comprar 10", wallet);

        wallet.sell(stock, 3);
        printWallet("Após vender 3", wallet);

        wallet.sell(stock, 7);
        printWallet("Após vender as 7 restantes", wallet);

        System.out.println("\nHistórico:");
        for (Transaction transaction : wallet.getTransactions()) {
            System.out.println(transaction);
        }
    }

    private static void printWallet(String title, Wallet wallet) {

        System.out.println("\n" + title);
        System.out.println(String.format(Locale.of("pt", "BR"), "Saldo: R$ %,.2f", wallet.getBalance()));

        System.out.println("Posições:");
        for (Position position : wallet.getPositions().values()) {
            System.out.println(position);
        }
    }
}
