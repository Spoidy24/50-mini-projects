import java.util.*;

/** Library Management System: catalogue, issue/return, search and fines. */
public class LibraryManagement {
    static class Book {
        int id; String title, author; boolean issued; String issuedTo; int daysIssued;
        Book(int id, String title, String author) { this.id=id; this.title=title; this.author=author; }
        public String toString() {
            return String.format("#%-3d %-28s by %-18s %s", id, title, author,
                issued ? "[ISSUED to " + issuedTo + "]" : "[AVAILABLE]");
        }
    }
    private final List<Book> books = new ArrayList<>();
    private int nextId = 1;
    LibraryManagement() {
        add("Clean Code", "Robert C. Martin"); add("Introduction to Algorithms", "CLRS");
        add("The Pragmatic Programmer", "Hunt & Thomas"); add("Java: The Complete Reference", "Herbert Schildt");
        add("Atomic Habits", "James Clear"); add("Design Patterns", "Gang of Four");
    }
    void add(String t, String a) { books.add(new Book(nextId++, t, a)); }
    Book find(int id) { for (Book b : books) if (b.id == id) return b; return null; }
    void list() { books.forEach(System.out::println); }
    void search(String q) {
        q = q.toLowerCase(); boolean found = false;
        for (Book b : books) if ((b.title + b.author).toLowerCase().contains(q)) { System.out.println(b); found = true; }
        if (!found) System.out.println("No matches for: " + q);
    }
    void issue(int id, String member) {
        Book b = find(id);
        if (b == null) System.out.println("Book not found.");
        else if (b.issued) System.out.println("Already issued to " + b.issuedTo);
        else { b.issued = true; b.issuedTo = member; b.daysIssued = 0; System.out.println("Issued: " + b.title + " -> " + member); }
    }
    void returnBook(int id, int days) {
        Book b = find(id);
        if (b == null || !b.issued) { System.out.println("That book is not issued."); return; }
        int fine = Math.max(0, days - 14) * 5; // Rs.5/day after 14 days
        System.out.println("Returned: " + b.title + " | Days kept: " + days + " | Fine: Rs." + fine);
        b.issued = false; b.issuedTo = null;
    }
    void stats() {
        long issued = books.stream().filter(b -> b.issued).count();
        System.out.printf("Total: %d | Issued: %d | Available: %d%n", books.size(), issued, books.size() - issued);
    }
    static boolean isDemo(String[] a) { return a.length > 0 && a[0].equals("--demo"); }
    public static void main(String[] args) {
        LibraryManagement lib = new LibraryManagement();
        if (isDemo(args)) {
            System.out.println("=== Library Demo ==="); lib.list();
            lib.issue(2, "Rahul"); lib.search("java"); lib.returnBook(2, 20); lib.stats(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.List 2.Add 3.Search 4.Issue 5.Return 6.Stats 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            String c = sc.nextLine().trim();
            try {
                switch (c) {
                    case "1" -> lib.list();
                    case "2" -> { System.out.print("Title: "); String t=sc.nextLine(); System.out.print("Author: "); lib.add(t, sc.nextLine()); System.out.println("Added."); }
                    case "3" -> { System.out.print("Search: "); lib.search(sc.nextLine()); }
                    case "4" -> { System.out.print("Book id: "); int id=Integer.parseInt(sc.nextLine()); System.out.print("Member: "); lib.issue(id, sc.nextLine()); }
                    case "5" -> { System.out.print("Book id: "); int id=Integer.parseInt(sc.nextLine()); System.out.print("Days kept: "); lib.returnBook(id, Integer.parseInt(sc.nextLine())); }
                    case "6" -> lib.stats();
                    case "0" -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input, try again."); }
        }
    }
}
