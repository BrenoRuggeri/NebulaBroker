package com.breno.nebulabroker;

import com.breno.nebulabroker.client.BrapiClient;
import com.breno.nebulabroker.model.Client;
import com.breno.nebulabroker.model.Position;
import com.breno.nebulabroker.model.Stock;
import com.breno.nebulabroker.model.Transaction;
import com.breno.nebulabroker.model.Wallet;
import com.breno.nebulabroker.service.BrokerService;
import io.github.cdimascio.dotenv.Dotenv;

import java.math.BigDecimal;
import java.util.Locale;

public class Main {

    private static final BigDecimal INITIAL_BALANCE = new BigDecimal("10000");
    private static final String SYMBOL = "ITUB4";

    static void main() {

        String token = Dotenv.load().get("BRAPI_TOKEN");
        BrapiClient brapiClient = new BrapiClient(token);
        Wallet wallet = new Wallet(INITIAL_BALANCE);
        Client client = new Client("Breno", wallet);
        BrokerService service = new BrokerService(brapiClient);

        Stock stock = service.quote(SYMBOL);
        System.out.println("Cotação: " + stock);

        service.buy(client, SYMBOL, 10);
        printWallet("Após comprar 10", wallet);

        service.sell(client, SYMBOL, 3);
        printWallet("Após vender 3", wallet);

        service.sell(client, SYMBOL, 7);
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
