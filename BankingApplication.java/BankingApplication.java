
// Banking applicationimport java.util.HashSet;
import java.util.Set;

/** A small bank account model with encapsulated state and validated transactions. */
class BankAccount {
    private static final Set<String> ACCOUNT_NUMBERS = new HashSet<>();

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;
    private boolean registered;

    /** Creates a placeholder account that must be completed with setters. */
    public BankAccount() {
        this.accountNumber = "UNASSIGNED";
        this.accountHolder = "UNASSIGNED";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    /** Creates a fully initialized account after validating every value. */
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double initialBalance) {
        String checkedNumber = requireNotEmpty(accountNumber, "Account number");
        this.accountHolder = requireNotEmpty(accountHolder, "Account holder");
        this.accountType = normaliseType(accountType);
        if (!(initialBalance >= 0.0) || !Double.isFinite(initialBalance)) {
            throw new IllegalArgumentException("Initial balance must be finite and non-negative.");
        }
        registerNumber(checkedNumber);
        this.accountNumber = checkedNumber;
        this.balance = initialBalance;
        this.registered = true;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }

    public void setAccountNumber(String accountNumber) {
        String checkedNumber = requireNotEmpty(accountNumber, "Account number");
        synchronized (ACCOUNT_NUMBERS) {
            if (checkedNumber.equals(this.accountNumber) && registered) return;
            if (ACCOUNT_NUMBERS.contains(checkedNumber)) {
                throw new IllegalArgumentException("Account number is already in use.");
            }
            ACCOUNT_NUMBERS.add(checkedNumber);
            if (registered) ACCOUNT_NUMBERS.remove(this.accountNumber);
            this.accountNumber = checkedNumber;
            this.registered = true;
        }
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = requireNotEmpty(accountHolder, "Account holder");
    }

    public void setAccountType(String accountType) {
        this.accountType = normaliseType(accountType);
    }

    public void deposit(double amount) {
        if (!(amount > 0.0) || !Double.isFinite(amount) || !Double.isFinite(balance + amount)) {
            throw new IllegalArgumentException("Deposit amount must be positive and keep the balance finite.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (!(amount > 0.0) || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Withdrawal amount must be positive and finite.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds. Available balance: "
                    + String.format("%.2f", balance));
        }
        balance -= amount;
    }

    public void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Balance        : %.2f%n", balance);
        System.out.println("-----------------------------");
    }

    private static String requireNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    private static String normaliseType(String type) {
        if (type != null) {
            String trimmed = type.trim();
            if (trimmed.equalsIgnoreCase("Savings")) return "Savings";
            if (trimmed.equalsIgnoreCase("Current")) return "Current";
        }
        throw new IllegalArgumentException("Account type must be Savings or Current.");
    }

    private static void registerNumber(String accountNumber) {
        synchronized (ACCOUNT_NUMBERS) {
            if (!ACCOUNT_NUMBERS.add(accountNumber)) {
                throw new IllegalArgumentException("Account number is already in use.");
            }
        }
    }
}

/** Demonstrates account creation, encapsulation, transactions, and validation. */
public class BankingApplication {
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


