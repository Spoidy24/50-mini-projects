import java.util.*;

/** Snake and Ladder: 2-4 players, dice rolls, snakes, ladders, exact-finish rule. */
public class SnakeAndLadder {
    static final Map<Integer,Integer> SNAKES = Map.of(16,6, 47,26, 49,11, 56,53, 62,19, 64,60, 87,24, 93,73, 95,75, 98,78);
    static final Map<Integer,Integer> LADDERS = Map.of(1,38, 4,14, 9,31, 21,42, 28,84, 36,44, 51,67, 71,91, 80,100);
    private final String[] names; private final int[] pos; private final Random rng;

    SnakeAndLadder(String[] names, long seed) { this.names = names; pos = new int[names.length]; rng = new Random(seed); }

    /** One turn. Returns true if this player just won. */
    boolean turn(int p, int roll) {
        int from = pos[p], to = from + roll;
        if (to > 100) { System.out.printf("%s rolled %d: needs exact roll, stays at %d%n", names[p], roll, from); return false; }
        String note = "";
        if (SNAKES.containsKey(to)) { note = "  Snake! " + to + " -> " + SNAKES.get(to); to = SNAKES.get(to); }
        else if (LADDERS.containsKey(to)) { note = "  Ladder! " + to + " -> " + LADDERS.get(to); to = LADDERS.get(to); }
        pos[p] = to;
        System.out.printf("%s rolled %d: %d -> %d%s%n", names[p], roll, from, to, note);
        return to == 100;
    }
    void board() {
        System.out.print("Positions: ");
        for (int i = 0; i < names.length; i++) System.out.printf("%s=%d  ", names[i], pos[i]);
        System.out.println();
    }
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Snake & Ladder Demo (seeded dice) ===");
            SnakeAndLadder g = new SnakeAndLadder(new String[]{"Rahul", "Ananya"}, 42);
            int p = 0, turns = 0;
            while (turns++ < 200) {
                if (g.turn(p, g.rng.nextInt(6) + 1)) { System.out.println("Winner: " + g.names[p] + " in " + turns + " turns!"); break; }
                p = (p + 1) % g.names.length;
            }
            g.board(); return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("How many players (2-4)? ");
        int n = 2;
        if (sc.hasNextLine()) try { n = Math.max(2, Math.min(4, Integer.parseInt(sc.nextLine().trim()))); } catch (Exception ignored) {}
        String[] names = new String[n];
        for (int i = 0; i < n; i++) { System.out.print("Player " + (i+1) + " name: "); names[i] = sc.hasNextLine() ? sc.nextLine().trim() : "P" + (i+1); if (names[i].isEmpty()) names[i] = "P" + (i+1); }
        SnakeAndLadder g = new SnakeAndLadder(names, System.currentTimeMillis());
        int p = 0;
        while (true) {
            System.out.print("\n" + names[p] + ", press Enter to roll (q to quit): ");
            if (!sc.hasNextLine()) return;
            if (sc.nextLine().trim().equalsIgnoreCase("q")) return;
            int roll = g.rng.nextInt(6) + 1;
            if (g.turn(p, roll)) { System.out.println(names[p] + " wins!"); g.board(); return; }
            if (roll != 6) p = (p + 1) % n; else System.out.println("Rolled a 6 - roll again!");
            g.board();
        }
    }
}
