package introduction;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() throws Exception {
//        TiingoClient tiingo = new TiingoClient();
//        String prices = tiingo.fetchPrices("KO", "2024-01-01", "2024-01-31");
//        ObjectMapper mapper = new ObjectMapper();
//        JsonNode days = mapper.readTree(prices);
//
//        JsonNode firstDay = days.get(0);
//        JsonNode lastDay = days.get(days.size() - 1);
//
//        double buyPrice = firstDay.get("adjClose").asDouble();
//        double sellPrice = lastDay.get("adjClose").asDouble();
//
//        double profit_precent = (sellPrice / buyPrice - 1) * 100;
//        System.out.println("Kupno: " + buyPrice + ", sprzedaz: " + sellPrice);
//        System.out.println("Zysk: " + profit_precent + "%");
        EdgarClient edgar = new EdgarClient();
        String facts = edgar.fetchCompanyFacts("0000021344");
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(facts);
        JsonNode epsList = root.get("facts").get("us-gaap").get("EarningsPerShareDiluted").get("units").get("USD/shares");
        System.out.println("Liczba wpisów EPS: " + epsList.size());
        JsonNode earliest = null;
        for (JsonNode entry : epsList) {
            String form = entry.get("form").asString();
            String start = entry.get("start").asString();
            String end = entry.get("end").asString();

            if (form.equals("10-K") && start.equals("2023-01-01") && end.equals("2023-12-31")) {
                if (earliest == null || entry.get("filed").asString().compareTo(earliest.get("filed").asString()) < 0) {
                    earliest = entry;
                }
            }
        }

        double eps = earliest.get("val").asDouble();
        String filed = earliest.get("filed").asString();
        System.out.println("EPS 2023: " + eps + ", znany od: " + filed);
        String from = LocalDate.parse(filed).plusDays(1).toString();
        String to = LocalDate.parse(filed).plusDays(10).toString();

        TiingoClient tiingo = new TiingoClient();
        JsonNode priceDays = mapper.readTree(tiingo.fetchPrices("KO", from, to));
        JsonNode dayAfter = priceDays.get(0);
        double price = dayAfter.get("close").asDouble();

        double pe = price / eps;
        System.out.println("Cena " + dayAfter.get("date").asString() + ": " + price);
        System.out.println("P/E Coca-Coli: " + String.format("%.2f", pe));
    }
}
