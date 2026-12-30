package stockbot.data;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

public class TiingoReaderTest {

    @Test
    void hasThirtyTickers() throws IOException {
        TiingoReader reader = new TiingoReader();
        int result = reader.readTickers().size();

        int expected = 30;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void tickersHaveOnlyAllowedCharacters() throws IOException {
        TiingoReader reader = new TiingoReader();
        List<String> tickers = reader.readTickers();

        for (String ticker : tickers) {
            // Dozwolone: duże litery, kropka i myślnik
            Assertions.assertTrue(ticker.matches("[A-Z.-]+"), "Niepoprawny ticker: " + ticker);
        }
    }
}
