package introduction;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class TiingoClient {

    public String fetchPrices(String ticker, String startDate, String endDate)
            throws IOException, InterruptedException {

        String token = Files.readString(Path.of("michals_part/tiingo.txt")).trim();
        if (token == null) {
            throw new IllegalStateException("Brak zmiennej srodowiskowej TIINGO_TOKEN");
        }

        String url = "https://api.tiingo.com/tiingo/daily/" + ticker
                + "/prices?startDate=" + startDate
                + "&endDate=" + endDate
                + "&token=" + token;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IllegalStateException("Tiingo zwrocilo blad " + response.statusCode() + ": " + response.body());
        }
        return response.body();
    }
}