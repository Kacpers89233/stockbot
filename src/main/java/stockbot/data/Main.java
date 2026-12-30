package stockbot.data;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {
        String token = System.getenv("TIINGO_TOKEN");
        if (token == null || token.isBlank()) {
            System.out.println("Brak tokena: ustaw zmienną środowiskową TIINGO_TOKEN");
            return;
        }

        List<String> tickers = new TiingoReader().readTickers();
        TiingoClient client = new TiingoClient(token);

        for (String ticker : tickers) {
            // Błąd jednej spółki nie przerywa pobierania pozostałych
            try {
                String csv = client.downloadPrices(ticker);
                client.savePrices(ticker, csv);
                System.out.println("Zapisano " + ticker);
            } catch (IOException e) {
                System.out.println("Błąd dla " + ticker + ": " + e.getMessage());
            }
        }
    }
}
