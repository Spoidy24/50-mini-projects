import java.util.*;

/** Student Grade System: marks, percentages, grades, class rank list. */
public class StudentGradeSystem {
    static class Student {
        String name; int[] marks; // DSA, Java/OOP, Maths, DBMS, OS
        Student(String n, int[] m) { name = n; marks = m; }
        int total() { return Arrays.stream(marks).sum(); }
        double percent() { return total() / (double) marks.length; }
        String grade() { double p = percent(); return p>=90?"A+":p>=80?"A":p>=70?"B":p>=60?"C":p>=40?"D":"F"; }
        boolean passed() { return Arrays.stream(marks).allMatch(m -> m >= 40); }
    }
    static final String[] SUBJECTS = {"DSA", "OOP/Java", "Maths", "DBMS", "OS"};
    private final List<Student> students = new ArrayList<>(List.of(
        new Student("Rahul", new int[]{88, 92, 79, 85, 90}),
        new Student("Ananya", new int[]{95, 91, 93, 89, 94}),
        new Student("Karan", new int[]{62, 70, 55, 68, 71}),
        new Student("Sneha", new int[]{78, 84, 82, 80, 76}),
        new Student("Vikram", new int[]{45, 52, 38, 49, 55})
    ));
    void report(Student s) {
        System.out.printf("%-10s ", s.name);
        for (int m : s.marks) System.out.printf("%4d", m);
        System.out.printf(" | Total %3d | %.1f%% | Grade %s | %s%n", s.total(), s.percent(), s.grade(), s.passed() ? "PASS" : "FAIL");
    }
    void reportCard() {
        System.out.print("Student    "); for (String s : SUBJECTS) System.out.printf("%4s", s.substring(0, Math.min(4, s.length())));
        System.out.println();
        students.forEach(this::report);
    }
    void ranks() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::percent).reversed());
        for (int i = 0; i < sorted.size(); i++)
            System.out.printf("Rank %d: %-10s %.1f%%%n", i + 1, sorted.get(i).name, sorted.get(i).percent());
    }
    void classStats() {
        double avg = students.stream().mapToDouble(Student::percent).average().orElse(0);
        long pass = students.stream().filter(Student::passed).count();
        System.out.printf("Class average: %.1f%% | Passed: %d/%d%n", avg, pass, students.size());
        for (int i = 0; i < SUBJECTS.length; i++) {
            int idx = i;
            double a = students.stream().mapToInt(s -> s.marks[idx]).average().orElse(0);
            System.out.printf("  %-9s average %.1f%n", SUBJECTS[i], a);
        }
    }
    public static void main(String[] args) {
        StudentGradeSystem sys = new StudentGradeSystem();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Grade System Demo ==="); sys.reportCard(); sys.ranks(); sys.classStats(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Report card 2.Add student 3.Ranks 4.Class stats 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> sys.reportCard();
                    case "2" -> { System.out.print("Name: "); String n = sc.nextLine(); int[] m = new int[SUBJECTS.length];
                                  for (int i = 0; i < SUBJECTS.length; i++) { System.out.print(SUBJECTS[i] + " marks (0-100): "); m[i] = Math.max(0, Math.min(100, Integer.parseInt(sc.nextLine()))); }
                                  sys.students.add(new Student(n, m)); System.out.println("Added."); }
                    case "3" -> sys.ranks();
                    case "4" -> sys.classStats();
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
