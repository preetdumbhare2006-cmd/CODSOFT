import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    static final String API_KEY = "6ca261ed7023904cae15afbb";

    public static String getApiResponse(String baseCurrency) throws Exception {
        String urlStr = "https://v6.exchangerate-api.com/v6/" +
                API_KEY + "/latest/" + baseCurrency;

        URL url = new URL(urlStr);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String line;
        StringBuilder response = new StringBuilder();

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        br.close();
        return response.toString();
    }

    public static double extractRate(String json, String target) {
        String search = "\"" + target + "\":";
        int index = json.indexOf(search);

        if (index == -1)
            return -1;

        int start = index + search.length();
        int end = json.indexOf(",", start);

        if (end == -1)
            end = json.indexOf("}", start);

        return Double.parseDouble(json.substring(start, end));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== LIVE CURRENCY CONVERTER =====");

            System.out.print("Enter Base Currency (USD, INR, EUR, GBP): ");
            String base = sc.nextLine().toUpperCase();

            System.out.print("Enter Target Currency: ");
            String target = sc.nextLine().toUpperCase();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            String json = getApiResponse(base);
            double rate = extractRate(json, target);

            if (rate == -1) {
                System.out.println("Invalid target currency code.");
            } else {
                double converted = amount * rate;

                System.out.printf("\n%.2f %s = %.2f %s\n",
                        amount, base, converted, target);
            }

        } catch (Exception e) {
            System.out.println("Error: Check internet/API/currency code.");
        }

        sc.close();
    }
}