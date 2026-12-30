package stockbot.data;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TiingoReader {

    // Ukośnik na początku oznacza: szukaj od głównego folderu resources
    private static final String FILE = "/30_big_companies.csv";

    public List<String> readTickers() throws IOException {
        List<String> tickers = new ArrayList<>();

        InputStream file = TiingoReader.class.getResourceAsStream(FILE);
        if (file == null) {
            throw new IOException("Nie znaleziono pliku " + FILE + " w resources");
        }

        // try (...) sam zamyka plik po zakończeniu czytania
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file, StandardCharsets.UTF_8))) {
            reader.readLine(); // pomijamy nagłówek

            String line;
            while ((line = reader.readLine()) != null) {
                String ticker = line.split(",")[0].trim(); // ticker to pierwsza kolumna
                if (!ticker.isEmpty()) {
                    tickers.add(ticker);
                }
            }
        }

        return tickers;
    }
}
