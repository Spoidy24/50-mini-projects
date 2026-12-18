import java.util.*;

/** Task Manager: priorities, due labels, completion stats, sorted views. */
public class TaskManager {
    enum Priority { HIGH, MEDIUM, LOW }
    static class Task {
        int id; String title, due; Priority priority; boolean done;
        Task(int id, String t, Priority p, String due) { this.id=id; title=t; priority=p; this.due=due; }
        public String toString() {
            return String.format("#%-3d [%s] %-32s %-7s due: %s", id, done ? "x" : " ", title, priority, due);
        }
    }
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    TaskManager() {
        add("Revise DSA: trees and graphs", Priority.HIGH, "Tomorrow");
        add("Finish Java mini-projects", Priority.HIGH, "Today");
        add("DBMS assignment", Priority.MEDIUM, "Friday");
        add("Clean hostel desk", Priority.LOW, "Sunday");
        add("Watch F1 highlights", Priority.LOW, "Tonight");
        tasks.get(4).done = true;
    }
    void add(String title, Priority p, String due) { tasks.add(new Task(nextId++, title, p, due)); }
    void list(boolean onlyPending) {
        tasks.stream().filter(t -> !onlyPending || !t.done)
             .sorted(Comparator.comparing((Task t) -> t.done).thenComparing(t -> t.priority))
             .forEach(System.out::println);
    }
    void toggle(int id) {
        for (Task t : tasks) if (t.id == id) { t.done = !t.done; System.out.println(t); return; }
        System.out.println("Task not found: " + id);
    }
    void delete(int id) { System.out.println(tasks.removeIf(t -> t.id == id) ? "Deleted #" + id : "Not found: " + id); }
    void stats() {
        long done = tasks.stream().filter(t -> t.done).count();
        double pct = tasks.isEmpty() ? 0 : 100.0 * done / tasks.size();
        System.out.printf("Done: %d/%d (%.0f%%)  [%s%s]%n", done, tasks.size(), pct,
            "#".repeat((int) (pct / 5)), "-".repeat(20 - (int) (pct / 5)));
        for (Priority p : Priority.values())
            System.out.printf("  %-7s pending: %d%n", p, tasks.stream().filter(t -> t.priority == p && !t.done).count());
    }
    public static void main(String[] args) {
        TaskManager tm = new TaskManager();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Task Manager Demo ==="); tm.list(false);
            tm.toggle(2); tm.add("Prepare for viva", Priority.HIGH, "Monday");
            System.out.println("Pending only:"); tm.list(true); tm.stats(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.List all 2.Pending 3.Add 4.Toggle done 5.Delete 6.Stats 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> tm.list(false);
                    case "2" -> tm.list(true);
                    case "3" -> { System.out.print("Title: "); String t=sc.nextLine();
                                  System.out.print("Priority (HIGH/MEDIUM/LOW): "); Priority p=Priority.valueOf(sc.nextLine().trim().toUpperCase());
                                  System.out.print("Due: "); tm.add(t, p, sc.nextLine()); System.out.println("Added."); }
                    case "4" -> { System.out.print("Task id: "); tm.toggle(Integer.parseInt(sc.nextLine())); }
                    case "5" -> { System.out.print("Task id: "); tm.delete(Integer.parseInt(sc.nextLine())); }
                    case "6" -> tm.stats();
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
