import java.util.*;

/** Currency Converter: offline indicative rates, cross-conversion via INR. */
public class CurrencyConverter {
    // Indicative units per 1 INR (offline sample rates, not live market data)
    private static final Map<String, Double> PER_INR = new LinkedHashMap<>();
    private static final Map<String, String> NAMES = new LinkedHashMap<>();
    static {
        add("INR", "Indian Rupee", 1.0); add("USD", "US Dollar", 0.0119);
        add("EUR", "Euro", 0.0110); add("GBP", "British Pound", 0.0094);
        add("JPY", "Japanese Yen", 1.85); add("AUD", "Australian Dollar", 0.0182);
        add("CAD", "Canadian Dollar", 0.0163); add("AED", "UAE Dirham", 0.0437);
        add("SGD", "Singapore Dollar", 0.0160); add("CNY", "Chinese Yuan", 0.086);
    }
    private static void add(String code, String name, double rate) { PER_INR.put(code, rate); NAMES.put(code, name); }

    static double convert(double amount, String from, String to) {
        from = from.toUpperCase(); to = to.toUpperCase();
        if (!PER_INR.containsKey(from) || !PER_INR.containsKey(to))
            throw new IllegalArgumentException("Unknown currency. Supported: " + PER_INR.keySet());
        double inInr = amount / PER_INR.get(from);
        return inInr * PER_INR.get(to);
    }
    static void show(double amount, String from, String to) {
        System.out.printf("%.2f %s = %.2f %s%n", amount, from.toUpperCase(), convert(amount, from, to), to.toUpperCase());
    }
    static void table(double inrAmount) {
        System.out.printf("Rs.%.2f in every currency:%n", inrAmount);
        PER_INR.forEach((code, rate) -> System.out.printf("  %-4s %-20s %12.2f%n", code, NAMES.get(code), inrAmount * rate));
    }
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Currency Converter Demo (offline indicative rates) ===");
            show(1000, "INR", "USD"); show(50, "USD", "INR"); show(100, "EUR", "GBP"); show(10000, "JPY", "INR");
            table(10000); return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Supported: " + PER_INR.keySet());
        while (true) {
            System.out.println("\n1.Convert 2.Rate table (from INR) 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> { System.out.print("Amount: "); double a = Double.parseDouble(sc.nextLine());
                                  System.out.print("From (e.g. INR): "); String f = sc.nextLine().trim();
                                  System.out.print("To (e.g. USD): "); show(a, f, sc.nextLine().trim()); }
                    case "2" -> { System.out.print("Amount in INR: "); table(Double.parseDouble(sc.nextLine())); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        }
    }
}
