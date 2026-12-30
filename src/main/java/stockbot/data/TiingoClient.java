package stockbot.data;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class TiingoClient {

    private static final String START_DATE = "2007-01-01";
    private static final Path DATA_FOLDER = Path.of("data");

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final String token;

    public TiingoClient(String token) {
        this.token = token;
    }

    // Pyta Tiingo o ceny jednej spółki i zwraca je jako tekst w formacie CSV
    public String downloadPrices(String ticker) throws IOException, InterruptedException {
        String url = "https://api.tiingo.com/tiingo/daily/" + ticker
                + "/prices?startDate=" + START_DATE + "&format=csv";

        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .header("Authorization", "Token " + token)
                .timeout(Duration.ofSeconds(30))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // Prawidłowy CSV zaczyna się od kolumny "date"; inaczej dostaliśmy komunikat o błędzie
        if (response.statusCode() != 200 || !response.body().startsWith("date")) {
            throw new IOException("Nie udało się pobrać " + ticker
                    + " (kod " + response.statusCode() + "): " + response.body());
        }

        return response.body();
    }

    // Zapisuje pobrany tekst do pliku, np. data/CAT.csv
    public void savePrices(String ticker, String csv) throws IOException {
        Files.createDirectories(DATA_FOLDER);
        Files.writeString(DATA_FOLDER.resolve(ticker + "_prices.csv"), csv);
    }
}
