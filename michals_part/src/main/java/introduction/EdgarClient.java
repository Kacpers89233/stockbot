package introduction;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EdgarClient {
    public String fetchCompanyFacts(String cik) throws IOException, InterruptedException {
        String url = "https://data.sec.gov/api/xbrl/companyfacts/CIK" + cik + ".json";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .header("User-Agent", "Michal Jozwik klient1722@gmail.com")
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IllegalStateException("Edgar zwrocil blad " + response.statusCode());
        }
        return response.body();
    }
}
