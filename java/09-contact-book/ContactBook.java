import java.util.*;

/** Contact Book: add/search/update/delete contacts with validation. */
public class ContactBook {
    record Contact(String name, String phone, String email, String group) {
        public String toString() { return String.format("%-16s %-14s %-26s [%s]", name, phone, email, group); }
    }
    private final List<Contact> contacts = new ArrayList<>(List.of(
        new Contact("Ananya Sharma", "9876543210", "ananya@example.com", "College"),
        new Contact("Karan Patel", "9123456780", "karan@example.com", "College"),
        new Contact("Mom", "9988776655", "mom@example.com", "Family"),
        new Contact("Prof. Das", "9000011111", "das@university.example", "Faculty")
    ));
    static boolean validPhone(String p) { return p.matches("[6-9]\\d{9}"); }
    static boolean validEmail(String e) { return e.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"); }

    boolean add(String n, String p, String e, String g) {
        if (!validPhone(p)) { System.out.println("Invalid phone (need 10 digits starting 6-9)."); return false; }
        if (!validEmail(e)) { System.out.println("Invalid email."); return false; }
        if (contacts.stream().anyMatch(c -> c.phone().equals(p))) { System.out.println("Phone already exists."); return false; }
        contacts.add(new Contact(n, p, e, g)); System.out.println("Added " + n); return true;
    }
    void search(String q) {
        q = q.toLowerCase(); boolean found = false;
        for (Contact c : contacts)
            if ((c.name() + c.phone() + c.email() + c.group()).toLowerCase().contains(q)) { System.out.println(c); found = true; }
        if (!found) System.out.println("No contacts match: " + q);
    }
    boolean delete(String name) {
        boolean removed = contacts.removeIf(c -> c.name().equalsIgnoreCase(name));
        System.out.println(removed ? "Deleted " + name : "Not found: " + name); return removed;
    }
    void list() {
        contacts.stream().sorted(Comparator.comparing(Contact::name)).forEach(System.out::println);
        System.out.println("Total contacts: " + contacts.size());
    }
    public static void main(String[] args) {
        ContactBook book = new ContactBook();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Contact Book Demo ==="); book.list();
            book.add("Sneha Rao", "9555012345", "sneha@example.com", "College");
            book.add("Bad Entry", "123", "not-an-email", "X");
            System.out.println("Search 'college':"); book.search("college");
            book.delete("Karan Patel"); book.list(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.List 2.Add 3.Search 4.Delete 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> book.list();
                    case "2" -> { System.out.print("Name: "); String n=sc.nextLine(); System.out.print("Phone: "); String p=sc.nextLine().trim();
                                  System.out.print("Email: "); String e=sc.nextLine().trim(); System.out.print("Group: "); book.add(n, p, e, sc.nextLine()); }
                    case "3" -> { System.out.print("Search: "); book.search(sc.nextLine()); }
                    case "4" -> { System.out.print("Name to delete: "); book.delete(sc.nextLine()); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
