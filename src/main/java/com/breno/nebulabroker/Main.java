package com.breno.nebulabroker;

import com.breno.nebulabroker.client.BrapiClient;
import io.github.cdimascio.dotenv.Dotenv;

public class Main {

    static void main() {

        String token = Dotenv.load().get("BRAPI_TOKEN");
        BrapiClient teste = new BrapiClient(token);




    }
}
