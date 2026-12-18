import java.util.*;

/** Railway Reservation: trains, seat classes, PNR booking, waitlist, cancellation. */
public class RailwayReservation {
    static class Train {
        String number, name, from, to; Map<String,Integer> seats = new LinkedHashMap<>(); Map<String,Double> fare = new LinkedHashMap<>();
        Train(String no, String name, String from, String to) { number=no; this.name=name; this.from=from; this.to=to;
            seats.put("SL", 3); seats.put("3AC", 2); seats.put("2AC", 1);
            fare.put("SL", 450.0); fare.put("3AC", 1150.0); fare.put("2AC", 1650.0); }
        public String toString() { return number + " " + name + "  " + from + " -> " + to + "  seats " + seats; }
    }
    record Ticket(String pnr, String passenger, String train, String cls, String status, double fare) {}
    private final List<Train> trains = new ArrayList<>(List.of(
        new Train("12801", "Purushottam Exp", "Patna", "Delhi"),
        new Train("18425", "Puri-Durg Exp", "Sambalpur", "Raipur"),
        new Train("22811", "Bhubaneswar Rajdhani", "Bhubaneswar", "Delhi")
    ));
    private final Map<String, Ticket> tickets = new LinkedHashMap<>();
    private final Queue<Ticket> waitlist = new ArrayDeque<>();
    private int pnrSeq = 85010001;

    Train find(String no) { for (Train t : trains) if (t.number.equals(no)) return t; return null; }
    void book(String passenger, String trainNo, String cls) {
        Train t = find(trainNo); cls = cls.toUpperCase();
        if (t == null || !t.seats.containsKey(cls)) { System.out.println("Invalid train/class."); return; }
        String pnr = String.valueOf(pnrSeq++);
        if (t.seats.get(cls) > 0) {
            t.seats.merge(cls, -1, Integer::sum);
            tickets.put(pnr, new Ticket(pnr, passenger, trainNo, cls, "CONFIRMED", t.fare.get(cls)));
            System.out.printf("PNR %s CONFIRMED %s on %s (%s) Fare Rs.%.2f%n", pnr, passenger, t.name, cls, t.fare.get(cls));
        } else {
            Ticket tk = new Ticket(pnr, passenger, trainNo, cls, "WAITLIST", t.fare.get(cls));
            tickets.put(pnr, tk); waitlist.add(tk);
            System.out.printf("PNR %s WAITLISTED %s on %s (%s)%n", pnr, passenger, t.name, cls);
        }
    }
    void cancel(String pnr) {
        Ticket tk = tickets.remove(pnr);
        if (tk == null) { System.out.println("PNR not found."); return; }
        System.out.println("Cancelled PNR " + pnr + " (" + tk.passenger() + "), refund Rs." + (tk.fare() * 0.9));
        if (tk.status().equals("CONFIRMED")) {
            Train t = find(tk.train()); t.seats.merge(tk.cls(), 1, Integer::sum);
            // Promote first matching waitlisted passenger
            for (Ticket w : new ArrayList<>(waitlist)) {
                if (w.train().equals(tk.train()) && w.cls().equals(tk.cls())) {
                    waitlist.remove(w); t.seats.merge(tk.cls(), -1, Integer::sum);
                    tickets.put(w.pnr(), new Ticket(w.pnr(), w.passenger(), w.train(), w.cls(), "CONFIRMED", w.fare()));
                    System.out.println("Waitlist promoted: " + w.passenger() + " (PNR " + w.pnr() + ") now CONFIRMED");
                    break;
                }
            }
        } else waitlist.remove(tk);
    }
    void status(String pnr) { Ticket t = tickets.get(pnr); System.out.println(t == null ? "PNR not found." : t); }

    public static void main(String[] args) {
        RailwayReservation rr = new RailwayReservation();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Railway Demo ==="); rr.trains.forEach(System.out::println);
            rr.book("Rahul", "12801", "3AC"); rr.book("Ananya", "12801", "3AC"); rr.book("Karan", "12801", "3AC");
            rr.cancel("85010001"); rr.status("85010003"); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Trains 2.Book 3.Cancel 4.PNR status 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> rr.trains.forEach(System.out::println);
                    case "2" -> { System.out.print("Passenger: "); String p=sc.nextLine(); System.out.print("Train no: "); String t=sc.nextLine().trim();
                                  System.out.print("Class (SL/3AC/2AC): "); rr.book(p, t, sc.nextLine().trim()); }
                    case "3" -> { System.out.print("PNR: "); rr.cancel(sc.nextLine().trim()); }
                    case "4" -> { System.out.print("PNR: "); rr.status(sc.nextLine().trim()); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
