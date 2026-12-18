import java.util.*;

/** Bank Account System: savings/current accounts, transfers, interest. */
public class BankAccountSystem {
    abstract static class Account {
        String number, holder; double balance; List<String> log = new ArrayList<>();
        Account(String n, String h, double b) { number = n; holder = h; balance = b; log.add("Opened with Rs." + b); }
        abstract double interestRate();
        abstract double minBalance();
        void deposit(double a) { if (a > 0) { balance += a; log.add("Deposit +Rs." + a); } }
        boolean withdraw(double a) {
            if (a <= 0 || balance - a < minBalance()) { System.out.println("Declined (min balance Rs." + minBalance() + ")."); return false; }
            balance -= a; log.add("Withdraw -Rs." + a); return true;
        }
        void applyInterest() { double i = balance * interestRate() / 100; balance += i; log.add(String.format("Interest +Rs.%.2f", i)); }
        public String toString() { return String.format("%s %-14s %-8s Rs.%.2f", number, holder, getClass().getSimpleName(), balance); }
    }
    static class Savings extends Account { Savings(String n,String h,double b){super(n,h,b);} double interestRate(){return 4.0;} double minBalance(){return 1000;} }
    static class Current extends Account { Current(String n,String h,double b){super(n,h,b);} double interestRate(){return 0.5;} double minBalance(){return 5000;} }

    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int seq = 1001;
    BankAccountSystem() {
        create("Rahul", true, 20000); create("Ananya", true, 35000); create("Campus Store", false, 80000);
    }
    String create(String holder, boolean savings, double opening) {
        String num = "ACC" + (seq++);
        accounts.put(num, savings ? new Savings(num, holder, opening) : new Current(num, holder, opening));
        return num;
    }
    void transfer(String from, String to, double amt) {
        Account a = accounts.get(from), b = accounts.get(to);
        if (a == null || b == null) { System.out.println("Account not found."); return; }
        if (a.withdraw(amt)) { b.deposit(amt); System.out.printf("Transferred Rs.%.2f %s -> %s%n", amt, from, to); }
    }
    void list() { accounts.values().forEach(System.out::println); }

    public static void main(String[] args) {
        BankAccountSystem bank = new BankAccountSystem();
        if (args.length > 0 && args[0].equals("--demo")) {
            System.out.println("=== Bank Demo ==="); bank.list();
            bank.transfer("ACC1001", "ACC1002", 2500);
            bank.accounts.get("ACC1001").applyInterest();
            bank.list(); bank.accounts.get("ACC1001").log.forEach(l -> System.out.println("  " + l)); return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.List 2.Create 3.Deposit 4.Withdraw 5.Transfer 6.Interest(all) 0.Exit");
            System.out.print("Choice: "); if (!sc.hasNextLine()) break;
            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> bank.list();
                    case "2" -> { System.out.print("Holder: "); String h=sc.nextLine(); System.out.print("Type (s/c): "); boolean s=sc.nextLine().trim().equalsIgnoreCase("s");
                                  System.out.print("Opening balance: "); System.out.println("Created " + bank.create(h, s, Double.parseDouble(sc.nextLine()))); }
                    case "3" -> { System.out.print("Account: "); Account a=bank.accounts.get(sc.nextLine().trim());
                                  if (a==null) System.out.println("Not found."); else { System.out.print("Amount: "); a.deposit(Double.parseDouble(sc.nextLine())); System.out.println(a); } }
                    case "4" -> { System.out.print("Account: "); Account a=bank.accounts.get(sc.nextLine().trim());
                                  if (a==null) System.out.println("Not found."); else { System.out.print("Amount: "); a.withdraw(Double.parseDouble(sc.nextLine())); System.out.println(a); } }
                    case "5" -> { System.out.print("From: "); String f=sc.nextLine().trim(); System.out.print("To: "); String t=sc.nextLine().trim();
                                  System.out.print("Amount: "); bank.transfer(f, t, Double.parseDouble(sc.nextLine())); }
                    case "6" -> { bank.accounts.values().forEach(Account::applyInterest); bank.list(); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) { System.out.println("Invalid input."); }
        }
    }
}
