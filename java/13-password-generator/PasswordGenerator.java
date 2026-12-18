import java.security.SecureRandom;
import java.util.*;

/** Password Generator: secure random passwords, strength meter, passphrase mode. */
public class PasswordGenerator {
    private static final String LOWER = "abcdefghjkmnpqrstuvwxyz"; // no confusing l/i/o
    private static final String UPPER = "ABCDEFGHJKMNPQRSTUVWXYZ";
    private static final String DIGITS = "23456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+";
    private static final String[] WORDS = {"river","tiger","mango","orbit","pencil","forest","rocket","coffee",
        "window","planet","guitar","monsoon","falcon","bridge","cricket","lantern"};
    private final SecureRandom rng = new SecureRandom();

    String generate(int length, boolean upper, boolean digits, boolean symbols) {
        length = Math.max(4, Math.min(64, length));
        String pool = LOWER + (upper ? UPPER : "") + (digits ? DIGITS : "") + (symbols ? SYMBOLS : "");
        StringBuilder sb = new StringBuilder();
        // Guarantee one char from each enabled class
        sb.append(pick(LOWER)); if (upper) sb.append(pick(UPPER));
        if (digits) sb.append(pick(DIGITS)); if (symbols) sb.append(pick(SYMBOLS));
        while (sb.length() < length) sb.append(pick(pool));
        // Shuffle so guaranteed chars are not always at the front
        List<Character> chars = new ArrayList<>();
        for (char c : sb.toString().toCharArray()) chars.add(c);
        Collections.shuffle(chars, rng);
        StringBuilder out = new StringBuilder(); chars.forEach(out::append);
        return out.substring(0, length);
    }
    private char pick(String s) { return s.charAt(rng.nextInt(s.length())); }
    String passphrase(int words) {
        StringJoiner joiner = new StringJoiner("-");
        for (int i = 0; i < Math.max(2, words); i++) joiner.add(WORDS[rng.nextInt(WORDS.length)]);
        return joiner + "-" + (10 + rng.nextInt(90));
    }
    static int strength(String p) {
        int score = 0;
        if (p.length() >= 8) score++; if (p.length() >= 12) score++; if (p.length() >= 16) score++;
        if (p.chars().anyMatch(Character::isUpperCase)) score++;
        if (p.chars().anyMatch(Character::isDigit)) score++;
        if (p.chars().anyMatch(c -> !Character.isLetterOrDigit(c))) score++;
        return score; // 0-6
    }
    static String strengthLabel(String p) {
        int s = strength(p);
        return (s <= 2 ? "Weak" : s <= 4 ? "Medium" : "Strong") + " (" + s + "/6) " + "#".repeat(s) + "-".repeat(6 - s);
    }
    public static void main(String[] args) {
        PasswordGenerator gen = new PasswordGenerator();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Password Generator Demo ===");
            for (int len : new int[]{8, 12, 16, 24}) {
                String p = gen.generate(len, true, true, true);
                System.out.printf("len=%-3d %s   %s%n", len, p, strengthLabel(p));
            }
            String phrase = gen.passphrase(4);
            System.out.println("Passphrase: " + phrase + "   " + strengthLabel(phrase));
            System.out.println("Check 'password123': " + strengthLabel("password123")); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Generate 2.Passphrase 3.Check strength 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> { System.out.print("Length: "); int len = Integer.parseInt(sc.nextLine());
                                  System.out.print("Symbols? (y/n): "); boolean sym = sc.nextLine().trim().equalsIgnoreCase("y");
                                  String p = gen.generate(len, true, true, sym);
                                  System.out.println(p + "   " + strengthLabel(p)); }
                    case "2" -> { System.out.print("Words: "); String p = gen.passphrase(Integer.parseInt(sc.nextLine()));
                                  System.out.println(p + "   " + strengthLabel(p)); }
                    case "3" -> { System.out.print("Password to check: "); System.out.println(strengthLabel(sc.nextLine())); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
