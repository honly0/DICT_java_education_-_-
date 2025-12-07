package CurrencyExchange;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import org.json.JSONObject;

public class CurrencyExchange {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); 

        
        System.out.print("Please, enter the number of mycoins you have: ");
        double mycoins = Double.parseDouble(scanner.nextLine());

        System.out.print("Please, enter the exchange rate (mycoin -> USD): ");
        double rateToUsd = Double.parseDouble(scanner.nextLine());

        double dollars = mycoins * rateToUsd;
        System.out.printf(Locale.US,
                "The total amount of dollars: %.2f%n%n", dollars);

        // ===== ЭТАП 2. Конвертация mycoin в несколько фиксированных валют =====
        // курсы можно поменять, если хочешь
        final double RATE_ARS = 0.82;    // 1 mycoin = 0.82 ARS
        final double RATE_HNL = 0.17;    // 1 mycoin = 0.17 HNL
        final double RATE_AUD = 1.9622;  // 1 mycoin = 1.9622 AUD
        final double RATE_MAD = 0.208;   // 1 mycoin = 0.208 MAD

        System.out.print("Enter amount of mycoins for multi-currency exchange: ");
        double mycoinsStage2 = Double.parseDouble(scanner.nextLine());

        double ars = mycoinsStage2 * RATE_ARS;
        double hnl = mycoinsStage2 * RATE_HNL;
        double aud = mycoinsStage2 * RATE_AUD;
        double mad = mycoinsStage2 * RATE_MAD;

        System.out.printf(Locale.US,
                "I will get %.2f ARS from the sale of %.2f mycoins.%n",
                ars, mycoinsStage2);
        System.out.printf(Locale.US,
                "I will get %.2f HNL from the sale of %.2f mycoins.%n",
                hnl, mycoinsStage2);
        System.out.printf(Locale.US,
                "I will get %.2f AUD from the sale of %.2f mycoins.%n",
                aud, mycoinsStage2);
        System.out.printf(Locale.US,
                "I will get %.2f MAD from the sale of %.2f mycoins.%n%n",
                mad, mycoinsStage2);

        // ===== ЭТАП 3. Получаем курсы с сайта FloatRates (USD и EUR) =====
        System.out.println("=== Online exchange rates from floatrates.com (Stage 3) ===");
        System.out.print("Enter base currency code (например, USD): ");
        String baseCode = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        // создаём HTTP-клиент
        HttpClient client = HttpClient.newHttpClient();

        String url = "http://www.floatrates.com/daily/" + baseCode + ".json";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // разбираем JSON-ответ
        JSONObject json = new JSONObject(response.body());

        // На сайте все коды валют в JSON идут в нижнем регистре
        if (json.has("usd")) {
            double usdRate = json.getJSONObject("usd").getDouble("rate");
            System.out.printf(Locale.US,
                    "1 %s = %.6f USD%n", baseCode.toUpperCase(Locale.ROOT), usdRate);
        }
        if (json.has("eur")) {
            double eurRate = json.getJSONObject("eur").getDouble("rate");
            System.out.printf(Locale.US,
                    "1 %s = %.6f EUR%n%n", baseCode.toUpperCase(Locale.ROOT), eurRate);
        }

        // ===== ЭТАП 4. Калькулятор с кешированием курсов =====
        System.out.println("=== Currency converter with cache (Stage 4) ===");
        System.out.println("Base currency stays the same: " + baseCode.toUpperCase(Locale.ROOT));

        // кеш для курсов: ключ = целевая валюта (в верхнем регистре), значение = курс
        Map<String, Double> cache = new HashMap<>();

        // по условию сразу кладём в кеш USD и EUR, если они есть
        if (json.has("usd") && !baseCode.equals("usd")) {
            cache.put("USD", json.getJSONObject("usd").getDouble("rate"));
        }
        if (json.has("eur") && !baseCode.equals("eur")) {
            cache.put("EUR", json.getJSONObject("eur").getDouble("rate"));
        }

        while (true) {
            System.out.print("\nEnter target currency code (empty line to exit): ");
            String targetCode = scanner.nextLine().trim();
            if (targetCode.isEmpty()) {
                break; // выходим из цикла — больше обменов не требуется
            }
            targetCode = targetCode.toUpperCase(Locale.ROOT);

            System.out.print("Enter amount you want to exchange: ");
            String amountLine = scanner.nextLine().trim();
            if (amountLine.isEmpty()) {
                // пустая строка — тоже выход
                break;
            }
            double amount = Double.parseDouble(amountLine);

            System.out.println("Checking the cache...");
            Double rate = cache.get(targetCode);

            if (rate != null) {
                System.out.println("It is in the cache!");
            } else {
                System.out.println("Sorry, but it is not in the cache!");
                // берём курс из уже полученного JSON
                String key = targetCode.toLowerCase(Locale.ROOT);
                if (json.has(key)) {
                    rate = json.getJSONObject(key).getDouble("rate");
                    cache.put(targetCode, rate); // кладём в кеш
                } else {
                    System.out.println("No rate for currency " + targetCode + " in floatrates data.");
                    continue;
                }
            }

            double result = amount * rate;
            System.out.printf(Locale.US,
                    "You received %.2f %s.%n", result, targetCode);
        }

        System.out.println("\nProgram finished.");
    }
}
