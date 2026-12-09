package banking;

/** Demonstrates account creation, encapsulation, transactions, and validation. */
public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("ACC1001", "Alice Wanjiru", "Savings", 5000.00);
        BankAccount account2 = new BankAccount();
        account2.setAccountNumber("ACC1002");
        account2.setAccountHolder("Brian Otieno");
        account2.setAccountType("Current");

        System.out.println("=== Initial account details ===");
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println("=== Using getters ===");
        System.out.println(account1.getAccountHolder() + " has account "
                + account1.getAccountNumber() + " with balance " + account1.getBalance());
        System.out.println(account2.getAccountHolder() + " has a "
                + account2.getAccountType() + " account.");

        System.out.println("\n=== Valid transactions ===");
        account1.deposit(2500.00);
        account1.withdraw(1000.00);
        account2.deposit(10000.00);
        account2.withdraw(3000.00);
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println("=== Invalid input demonstrations ===");
        try { account1.deposit(-500); }
        catch (IllegalArgumentException e) { System.out.println("Deposit failed: " + e.getMessage()); }
        try { account1.withdraw(0); }
        catch (IllegalArgumentException e) { System.out.println("Withdrawal failed: " + e.getMessage()); }
        try { account2.withdraw(50000); }
        catch (IllegalArgumentException e) { System.out.println("Withdrawal failed: " + e.getMessage()); }
        try { account1.setAccountHolder("   "); }
        catch (IllegalArgumentException e) { System.out.println("Update failed: " + e.getMessage()); }
        try { account1.setAccountType("Fixed"); }
        catch (IllegalArgumentException e) { System.out.println("Update failed: " + e.getMessage()); }
        try { new BankAccount("ACC1001", "Carol Mwangi", "Savings", 100); }
        catch (IllegalArgumentException e) { System.out.println("Creation failed: " + e.getMessage()); }
        try { new BankAccount("", "Carol Mwangi", "Savings", 100); }
        catch (IllegalArgumentException e) { System.out.println("Creation failed: " + e.getMessage()); }
        try { new BankAccount("ACC1003", "Carol Mwangi", "Savings", -100); }
        catch (IllegalArgumentException e) { System.out.println("Creation failed: " + e.getMessage()); }

        System.out.println("\n=== Final account details ===");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}
