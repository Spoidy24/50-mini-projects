import java.util.*;

/** ATM Simulator: PIN login, balance, deposit, withdrawal, mini-statement. Demo PIN: 1234 */
public class AtmSimulator {
    private double balance = 25000;
    private final String pin = "1234";
    private final List<String> history = new ArrayList<>(List.of("Opening balance Rs.25000.00"));
    private int attempts = 0;

    boolean login(String entered) {
        if (attempts >= 3) { System.out.println("Card blocked: too many wrong PINs."); return false; }
        if (pin.equals(entered)) { attempts = 0; return true; }
        attempts++; System.out.println("Wrong PIN. Attempts left: " + (3 - attempts)); return false;
    }
    void deposit(double amt) {
        if (amt <= 0) { System.out.println("Amount must be positive."); return; }
        balance += amt; history.add(String.format("Deposit  +Rs.%.2f  Balance Rs.%.2f", amt, balance));
        System.out.printf("Deposited Rs.%.2f. Balance: Rs.%.2f%n", amt, balance);
    }
    void withdraw(double amt) {
        if (amt <= 0 || amt % 100 != 0) System.out.println("Enter a positive multiple of 100.");
        else if (amt > balance) System.out.println("Insufficient balance.");
        else if (amt > 20000) System.out.println("Daily limit is Rs.20000.");
        else { balance -= amt; history.add(String.format("Withdraw -Rs.%.2f  Balance Rs.%.2f", amt, balance));
               System.out.printf("Please collect Rs.%.2f. Balance: Rs.%.2f%n", amt, balance); }
    }
    void statement() { System.out.println("--- Mini Statement ---"); history.forEach(System.out::println); }

    public static void main(String[] args) {
        AtmSimulator atm = new AtmSimulator();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== ATM Demo (PIN 1234) ===");
            System.out.println("Login: " + atm.login("1234"));
            atm.deposit(5000); atm.withdraw(3000); atm.withdraw(150); atm.statement(); return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter PIN (demo: 1234): ");
        while (sc.hasNextLine() && !atm.login(sc.nextLine().trim())) {
            if (atm.attempts >= 3) return;
            System.out.print("Enter PIN: ");
        }
        if (!sc.hasNextLine() && atm.attempts > 0) return;
        while (true) {
            System.out.println("\n1.Balance 2.Deposit 3.Withdraw 4.Statement 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            String c = sc.nextLine().trim();
            try {
                switch (c) {
                    case "1" -> System.out.printf("Balance: Rs.%.2f%n", atm.balance);
                    case "2" -> { System.out.print("Amount: "); atm.deposit(Double.parseDouble(sc.nextLine())); }
                    case "3" -> { System.out.print("Amount: "); atm.withdraw(Double.parseDouble(sc.nextLine())); }
                    case "4" -> atm.statement();
                    case "0" -> { System.out.println("Thank you!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
