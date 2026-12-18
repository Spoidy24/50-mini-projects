import java.util.*;

/** Text Analyser: word/char/sentence counts, reading time, top words, readability. */
public class TextAnalyser {
    static final String SAMPLE = "Java is a class based object oriented programming language. "
        + "Java programs run on the Java Virtual Machine, so Java code is portable across platforms. "
        + "Students learn Java to understand object oriented design, data structures, and problem solving. "
        + "Practice makes Java easier every single day!";
    private static final Set<String> STOP = Set.of("the","a","an","is","are","and","or","to","of","in","on","so","it","this","that");

    static void analyse(String text) {
        String[] words = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").trim().split("\\s+");
        if (words.length == 1 && words[0].isEmpty()) words = new String[0];
        long sentences = text.chars().filter(c -> c == '.' || c == '!' || c == '?').count();
        long chars = text.length(), noSpaces = text.replaceAll("\\s", "").length();
        double avgWordLen = words.length == 0 ? 0 : (double) Arrays.stream(words).mapToInt(String::length).sum() / words.length;
        double readingMins = words.length / 200.0; // ~200 wpm

        Map<String,Integer> freq = new HashMap<>();
        for (String w : words) if (!STOP.contains(w)) freq.merge(w, 1, Integer::sum);
        List<Map.Entry<String,Integer>> top = new ArrayList<>(freq.entrySet());
        top.sort(Map.Entry.<String,Integer>comparingByValue().reversed().thenComparing(Map.Entry::getKey));

        String longest = Arrays.stream(words).max(Comparator.comparingInt(String::length)).orElse("-");
        System.out.printf("Characters: %d (without spaces: %d)%n", chars, noSpaces);
        System.out.printf("Words: %d | Unique (excl. stopwords): %d | Sentences: %d%n", words.length, freq.size(), Math.max(1, sentences));
        System.out.printf("Avg word length: %.2f | Avg sentence length: %.1f words%n", avgWordLen,
            sentences == 0 ? words.length : (double) words.length / sentences);
        System.out.printf("Reading time: %.1f min | Longest word: %s%n", readingMins, longest);
        System.out.println("Top words:");
        top.stream().limit(8).forEach(e -> System.out.printf("  %-14s %d %s%n", e.getKey(), e.getValue(), "#".repeat(e.getValue())));
        double score = 206.835 - 1.015 * (sentences == 0 ? words.length : (double) words.length / sentences) - 84.6 * (avgWordLen / 4.7);
        System.out.printf("Rough readability score: %.0f (%s)%n", score,
            score >= 70 ? "easy to read" : score >= 50 ? "fairly easy" : "dense / academic");
    }
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Text Analyser Demo ==="); System.out.println(SAMPLE + "\n"); analyse(SAMPLE); return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Paste/type your text, then an empty line to analyse (or just press Enter for sample):");
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) { String line = sc.nextLine(); if (line.isBlank()) break; sb.append(line).append(' '); }
        analyse(sb.length() == 0 ? SAMPLE : sb.toString());
    }
}
