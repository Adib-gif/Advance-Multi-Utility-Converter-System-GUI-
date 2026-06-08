import java.util.Scanner;
import javax.swing.*;

class CurrencyConverter extends Converter {

    public void convert() {
        try {
            try (Scanner sc = new Scanner(System.in)) {
                System.out.print("USD Amount: ");
                double amount = sc.nextDouble();

                var url = new java.net.URI("https://api.exchangerate-api.com/v4/latest/USD").toURL();
                try (Scanner api = new Scanner(url.openStream())) {
                    StringBuilder data = new StringBuilder();
                    while (api.hasNext()) data.append(api.nextLine());

                    String json = data.toString();
                    double rate = extractRate(json, "BDT");

                    System.out.println("BDT: " + (amount * rate));
                }
            }
        } catch (Exception e) {
            System.out.println("API Error!");
        }
    }

    private double extractRate(String json, String cur) {
        String key = "\"" + cur + "\"";
        int index = json.indexOf(key);
        if (index < 0) {
            return 0.0;
        }

        index = json.indexOf(":", index);
        if (index < 0) {
            return 0.0;
        }

        int start = index + 1;
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) {
            start++;
        }

        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end))
                || json.charAt(end) == '.'
                || json.charAt(end) == 'e'
                || json.charAt(end) == 'E'
                || json.charAt(end) == '+'
                || json.charAt(end) == '-')) {
            end++;
        }

        if (start >= end) {
            return 0.0;
        }

        String number = json.substring(start, end).trim();
        if (number.isEmpty()) {
            return 0.0;
        }

        return Double.parseDouble(number);
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"USD", "EUR", "GBP", "JPY", "INR", "BDT"};
        String[] resultLabels = {"USD", "EUR", "GBP", "JPY", "INR", "BDT"};

        return GUI.buildPanel("Currency Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[6];

            try {
                String baseCurrency = fromUnits[fromIndex];
                var url = new java.net.URI("https://api.exchangerate-api.com/v4/latest/" + baseCurrency).toURL();
                try (Scanner api = new Scanner(url.openStream())) {
                    StringBuilder data = new StringBuilder();
                    while (api.hasNext()) data.append(api.nextLine());

                    String json = data.toString();

                    results[0] = value * extractRate(json, "USD");
                    results[1] = value * extractRate(json, "EUR");
                    results[2] = value * extractRate(json, "GBP");
                    results[3] = value * extractRate(json, "JPY");
                    results[4] = value * extractRate(json, "INR");
                    results[5] = value * extractRate(json, "BDT");
                }

            } catch (Exception e) {
                for (int i = 0; i < results.length; i++) {
                    results[i] = 0;
                }
            }

            return results;
        });
    }
}