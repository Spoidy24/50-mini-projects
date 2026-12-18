import java.util.*;

/** Hotel Booking: room types, availability, booking with GST, cancellation. */
public class HotelBooking {
    static class Room {
        int number; String type; double pricePerNight; String guest; int nights;
        Room(int n, String t, double p) { number=n; type=t; pricePerNight=p; }
        boolean free() { return guest == null; }
        public String toString() {
            return String.format("Room %-4d %-8s Rs.%.0f/night  %s", number, type, pricePerNight,
                free() ? "AVAILABLE" : "Booked by " + guest + " (" + nights + " nights)");
        }
    }
    private final List<Room> rooms = new ArrayList<>(List.of(
        new Room(101, "Single", 1200), new Room(102, "Single", 1200),
        new Room(201, "Double", 2200), new Room(202, "Double", 2200),
        new Room(301, "Deluxe", 4500), new Room(401, "Suite", 8000)
    ));
    void list() { rooms.forEach(System.out::println); }
    Room find(int n) { for (Room r : rooms) if (r.number == n) return r; return null; }
    void book(int number, String guest, int nights) {
        Room r = find(number);
        if (r == null) System.out.println("No such room.");
        else if (!r.free()) System.out.println("Room " + number + " is already booked.");
        else if (nights <= 0) System.out.println("Nights must be positive.");
        else {
            r.guest = guest; r.nights = nights;
            double base = r.pricePerNight * nights, gst = base * 0.12;
            System.out.printf("Booked Room %d (%s) for %s, %d night(s)%n  Base Rs.%.2f + GST(12%%) Rs.%.2f = Total Rs.%.2f%n",
                number, r.type, guest, nights, base, gst, base + gst);
        }
    }
    void cancel(int number) {
        Room r = find(number);
        if (r == null || r.free()) System.out.println("Nothing to cancel for room " + number);
        else { System.out.println("Cancelled booking of " + r.guest + " (Room " + number + ")"); r.guest = null; r.nights = 0; }
    }
    void search(String type, double maxPrice) {
        rooms.stream().filter(r -> r.free() && r.type.equalsIgnoreCase(type) && r.pricePerNight <= maxPrice)
             .forEach(System.out::println);
    }
    public static void main(String[] args) {
        HotelBooking hotel = new HotelBooking();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Hotel Demo ==="); hotel.list();
            hotel.book(201, "Rahul", 3); hotel.book(201, "Someone Else", 1);
            System.out.println("Free Double rooms under Rs.3000:"); hotel.search("Double", 3000);
            hotel.cancel(201); hotel.list(); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Rooms 2.Book 3.Cancel 4.Search 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> hotel.list();
                    case "2" -> { System.out.print("Room no: "); int n=Integer.parseInt(sc.nextLine()); System.out.print("Guest: "); String g=sc.nextLine();
                                  System.out.print("Nights: "); hotel.book(n, g, Integer.parseInt(sc.nextLine())); }
                    case "3" -> { System.out.print("Room no: "); hotel.cancel(Integer.parseInt(sc.nextLine())); }
                    case "4" -> { System.out.print("Type (Single/Double/Deluxe/Suite): "); String t=sc.nextLine(); System.out.print("Max price: "); hotel.search(t, Double.parseDouble(sc.nextLine())); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
