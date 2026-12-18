import java.util.*;

/** Shopping Cart: product catalogue, cart, discount coupons, GST bill/checkout. */
public class ShoppingCart {
    record Product(String sku, String name, double price) {}
    private static final List<Product> CATALOG = List.of(
        new Product("P01", "Wireless Earbuds", 1999), new Product("P02", "Java Programming Book", 699),
        new Product("P03", "Backpack", 1299), new Product("P04", "Water Bottle 1L", 399),
        new Product("P05", "Desk Lamp", 899), new Product("P06", "Notebook Pack (5)", 249)
    );
    private static final Map<String, Double> COUPONS = Map.of("STUDENT10", 0.10, "FEST20", 0.20, "FIRST5", 0.05);
    private final Map<String, Integer> cart = new LinkedHashMap<>();
    private String coupon;

    Product find(String sku) { for (Product p : CATALOG) if (p.sku().equalsIgnoreCase(sku)) return p; return null; }
    void catalog() { CATALOG.forEach(p -> System.out.printf("%s  %-24s Rs.%.2f%n", p.sku(), p.name(), p.price())); }
    void add(String sku, int qty) {
        Product p = find(sku);
        if (p == null || qty <= 0) { System.out.println("Invalid SKU/quantity."); return; }
        cart.merge(p.sku(), qty, Integer::sum); System.out.println("Added " + qty + " x " + p.name());
    }
    void remove(String sku) { System.out.println(cart.remove(sku.toUpperCase()) != null ? "Removed " + sku : "Not in cart: " + sku); }
    double subtotal() { return cart.entrySet().stream().mapToDouble(e -> find(e.getKey()).price() * e.getValue()).sum(); }
    void applyCoupon(String code) {
        if (COUPONS.containsKey(code.toUpperCase())) { coupon = code.toUpperCase(); System.out.println("Coupon applied: " + coupon); }
        else System.out.println("Invalid coupon. Try STUDENT10 / FEST20 / FIRST5");
    }
    void bill() {
        if (cart.isEmpty()) { System.out.println("Cart is empty."); return; }
        System.out.println("--- Your Cart ---");
        cart.forEach((sku, qty) -> { Product p = find(sku);
            System.out.printf("%-24s x%-3d Rs.%.2f%n", p.name(), qty, p.price() * qty); });
        double sub = subtotal();
        double discount = coupon == null ? 0 : sub * COUPONS.get(coupon);
        double delivery = sub - discount >= 999 ? 0 : 49;
        double gst = (sub - discount) * 0.18;
        System.out.printf("Subtotal: Rs.%.2f%nDiscount%s: -Rs.%.2f%nDelivery: %s%nGST (18%%): Rs.%.2f%nTOTAL: Rs.%.2f%n",
            sub, coupon == null ? "" : " (" + coupon + ")", discount,
            delivery == 0 ? "FREE" : "Rs." + delivery, gst, sub - discount + delivery + gst);
    }
    void checkout() { bill(); if (!cart.isEmpty()) { System.out.println("Order placed! Thank you for shopping."); cart.clear(); coupon = null; } }

    public static void main(String[] args) {
        ShoppingCart shop = new ShoppingCart();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Shopping Cart Demo ==="); shop.catalog();
            shop.add("P02", 1); shop.add("P01", 1); shop.add("P06", 2);
            shop.applyCoupon("STUDENT10"); shop.checkout(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Catalogue 2.Add 3.Remove 4.Coupon 5.Bill 6.Checkout 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> shop.catalog();
                    case "2" -> { System.out.print("SKU: "); String s=sc.nextLine().trim(); System.out.print("Qty: "); shop.add(s, Integer.parseInt(sc.nextLine())); }
                    case "3" -> { System.out.print("SKU: "); shop.remove(sc.nextLine().trim()); }
                    case "4" -> { System.out.print("Coupon code: "); shop.applyCoupon(sc.nextLine().trim()); }
                    case "5" -> shop.bill();
                    case "6" -> shop.checkout();
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
