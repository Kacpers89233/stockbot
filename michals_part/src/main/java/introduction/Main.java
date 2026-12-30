package introduction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() throws Exception {
        TiingoClient tiingo = new TiingoClient();
        String prices = tiingo.fetchPrices("KO", "2024-01-01", "2024-01-31");
        IO.println(prices);
    }
}
