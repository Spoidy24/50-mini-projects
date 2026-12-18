import java.util.*;

/** Expense Tracker: categorised spending, monthly totals, budget warnings. */
public class ExpenseTracker {
    record Expense(String title, String category, double amount, String date) {}
    private final List<Expense> expenses = new ArrayList<>();
    private double budget = 15000;

    ExpenseTracker() {
        add("Mess food", "Food", 3200, "2026-12-01"); add("Bus pass", "Travel", 800, "2026-12-03");
        add("Notebook + pens", "Study", 450, "2026-12-05"); add("Movie night", "Fun", 600, "2026-12-07");
        add("Mobile recharge", "Bills", 299, "2026-12-09"); add("Canteen snacks", "Food", 750, "2026-12-11");
    }
    void add(String t, String c, double a, String d) { if (a > 0) expenses.add(new Expense(t, c, a, d)); }
    double total() { return expenses.stream().mapToDouble(Expense::amount).sum(); }
    void list() { expenses.forEach(e -> System.out.printf("%s  %-22s %-8s Rs.%.2f%n", e.date(), e.title(), e.category(), e.amount())); }
    void byCategory() {
        Map<String, Double> map = new TreeMap<>();
        expenses.forEach(e -> map.merge(e.category(), e.amount(), Double::sum));
        double t = total();
        map.forEach((k, v) -> System.out.printf("%-8s Rs.%8.2f  %5.1f%%  %s%n", k, v, t==0?0:100*v/t, "#".repeat((int)(t==0?0:30*v/t))));
    }
    void summary() {
        double t = total();
        System.out.printf("Total spent: Rs.%.2f | Budget: Rs.%.2f | Remaining: Rs.%.2f%n", t, budget, budget - t);
        if (t > budget) System.out.println("WARNING: Over budget!");
        else if (t > 0.8 * budget) System.out.println("Heads up: over 80% of budget used.");
        expenses.stream().max(Comparator.comparingDouble(Expense::amount))
            .ifPresent(e -> System.out.println("Biggest expense: " + e.title() + " Rs." + e.amount()));
    }
    public static void main(String[] args) {
        ExpenseTracker tr = new ExpenseTracker();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Expense Demo ==="); tr.list(); tr.byCategory(); tr.summary(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.List 2.Add 3.By category 4.Summary 5.Set budget 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> tr.list();
                    case "2" -> { System.out.print("Title: "); String t=sc.nextLine(); System.out.print("Category: "); String c=sc.nextLine();
                                  System.out.print("Amount: "); double a=Double.parseDouble(sc.nextLine());
                                  System.out.print("Date (yyyy-mm-dd): "); tr.add(t, c, a, sc.nextLine()); System.out.println("Added."); }
                    case "3" -> tr.byCategory();
                    case "4" -> tr.summary();
                    case "5" -> { System.out.print("Monthly budget: "); tr.budget = Double.parseDouble(sc.nextLine()); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
