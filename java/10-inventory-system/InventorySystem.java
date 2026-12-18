import java.util.*;

/** Inventory System: stock levels, low-stock alerts, stock value, reorder list. */
public class InventorySystem {
    static class Item {
        String sku, name; int qty, reorderAt; double price;
        Item(String s, String n, int q, double p, int r) { sku=s; name=n; qty=q; price=p; reorderAt=r; }
        double value() { return qty * price; }
        public String toString() {
            return String.format("%-8s %-22s qty=%-4d Rs.%-8.2f value=Rs.%-10.2f %s",
                sku, name, qty, price, value(), qty <= reorderAt ? "<< LOW STOCK" : "");
        }
    }
    private final Map<String, Item> items = new LinkedHashMap<>();
    InventorySystem() {
        add("KB-01", "Mechanical Keyboard", 25, 3499, 5);
        add("MS-01", "Wireless Mouse", 4, 1299, 10);
        add("MN-01", "27in Monitor", 12, 15999, 3);
        add("CB-01", "USB-C Cable", 120, 399, 20);
        add("HD-01", "Headphones", 8, 4999, 8);
    }
    void add(String sku, String name, int qty, double price, int reorder) { items.put(sku, new Item(sku, name, qty, price, reorder)); }
    void sell(String sku, int n) {
        Item i = items.get(sku);
        if (i == null) System.out.println("Unknown SKU: " + sku);
        else if (n <= 0 || n > i.qty) System.out.println("Cannot sell " + n + " (in stock: " + i.qty + ")");
        else { i.qty -= n; System.out.printf("Sold %d x %s for Rs.%.2f. Left: %d%n", n, i.name, n * i.price, i.qty); }
    }
    void restock(String sku, int n) {
        Item i = items.get(sku);
        if (i == null) System.out.println("Unknown SKU: " + sku);
        else { i.qty += n; System.out.println("Restocked " + i.name + " -> " + i.qty); }
    }
    void list() { items.values().forEach(System.out::println); }
    void report() {
        double total = items.values().stream().mapToDouble(Item::value).sum();
        int units = items.values().stream().mapToInt(i -> i.qty).sum();
        System.out.printf("SKUs: %d | Units: %d | Stock value: Rs.%.2f%n", items.size(), units, total);
        System.out.println("Reorder list:");
        items.values().stream().filter(i -> i.qty <= i.reorderAt)
            .forEach(i -> System.out.printf("  %s %s: order %d more%n", i.sku, i.name, (i.reorderAt * 2 - i.qty)));
    }
    public static void main(String[] args) {
        InventorySystem inv = new InventorySystem();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Inventory Demo ==="); inv.list();
            inv.sell("MS-01", 2); inv.sell("MN-01", 99); inv.restock("MS-01", 20); inv.report(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.List 2.Add 3.Sell 4.Restock 5.Report 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> inv.list();
                    case "2" -> { System.out.print("SKU: "); String s=sc.nextLine().trim(); System.out.print("Name: "); String n=sc.nextLine();
                                  System.out.print("Qty: "); int q=Integer.parseInt(sc.nextLine()); System.out.print("Price: "); double p=Double.parseDouble(sc.nextLine());
                                  System.out.print("Reorder at: "); inv.add(s, n, q, p, Integer.parseInt(sc.nextLine())); System.out.println("Added."); }
                    case "3" -> { System.out.print("SKU: "); String s=sc.nextLine().trim(); System.out.print("Qty: "); inv.sell(s, Integer.parseInt(sc.nextLine())); }
                    case "4" -> { System.out.print("SKU: "); String s=sc.nextLine().trim(); System.out.print("Qty: "); inv.restock(s, Integer.parseInt(sc.nextLine())); }
                    case "5" -> inv.report();
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
