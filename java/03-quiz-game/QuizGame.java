import java.util.*;

/** Quiz Game: shuffled MCQs, scoring, streaks and a grade at the end. */
public class QuizGame {
    record Question(String text, String[] options, int answer, String topic) {}
    static List<Question> bank() {
        return new ArrayList<>(List.of(
            new Question("Which keyword creates an object in Java?", new String[]{"make","new","create","alloc"}, 1, "Java"),
            new Question("Time complexity of binary search?", new String[]{"O(n)","O(log n)","O(n log n)","O(1)"}, 1, "DSA"),
            new Question("Which data structure is LIFO?", new String[]{"Queue","Stack","Heap","Graph"}, 1, "DSA"),
            new Question("JVM stands for?", new String[]{"Java Virtual Machine","Java Vendor Module","Joint Virtual Memory","Java Verified Method"}, 0, "Java"),
            new Question("Which sort has O(n log n) average case?", new String[]{"Bubble","Insertion","Merge","Selection"}, 2, "DSA"),
            new Question("Default value of an int field?", new String[]{"null","0","-1","undefined"}, 1, "Java"),
            new Question("Which collection forbids duplicates?", new String[]{"List","Set","Queue","Deque"}, 1, "Java"),
            new Question("Inheritance keyword in Java?", new String[]{"implements","inherits","extends","super"}, 2, "OOP"),
            new Question("Which is NOT a primitive type?", new String[]{"int","boolean","String","char"}, 2, "Java"),
            new Question("FIFO structure is a...?", new String[]{"Stack","Queue","Tree","Set"}, 1, "DSA")
        ));
    }
    static String grade(double pct) { return pct>=90?"S":pct>=75?"A":pct>=60?"B":pct>=40?"C":"Keep practising"; }

    public static void main(String[] args) {
        List<Question> qs = bank();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Quiz Demo (auto-answering) ===");
            int score = 0;
            for (int i = 0; i < qs.size(); i++) {
                Question q = qs.get(i);
                System.out.printf("Q%d [%s] %s%n   Answer: %s%n", i+1, q.topic(), q.text(), q.options()[q.answer()]);
                score++;
            }
            System.out.printf("Score: %d/%d (100%%) Grade: %s%n", score, qs.size(), grade(100)); return;
        }
        Collections.shuffle(qs, new Random());
        Scanner sc = new Scanner(System.in);
        int score = 0, streak = 0, best = 0;
        System.out.println("Answer with 1-4. Good luck!");
        for (int i = 0; i < qs.size(); i++) {
            Question q = qs.get(i);
            System.out.printf("%nQ%d [%s] %s%n", i+1, q.topic(), q.text());
            for (int j = 0; j < q.options().length; j++) System.out.printf("  %d) %s%n", j+1, q.options()[j]);
            System.out.print("Your answer: ");
            if (!sc.hasNextLine()) break;
            try {
                int a = Integer.parseInt(sc.nextLine().trim()) - 1;
                if (a == q.answer()) { score++; streak++; best = Math.max(best, streak); System.out.println("Correct! Streak: " + streak); }
                else { streak = 0; System.out.println("Wrong. Correct: " + q.options()[q.answer()]); }
            } catch (Exception e) { streak = 0; System.out.println("Invalid. Correct: " + q.options()[q.answer()]); }
        }
        double pct = 100.0 * score / qs.size();
        System.out.printf("%nScore: %d/%d (%.0f%%) Best streak: %d Grade: %s%n", score, qs.size(), pct, best, grade(pct));
    }
}
