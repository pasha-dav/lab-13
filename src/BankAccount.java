public class BankAccount {
    private final String iban;
    private double balance;

    public BankAccount(String iban, double initialBalance) {
        this.iban = iban;
        this.balance = initialBalance;
    }

    public String getIban() {
        return iban;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalStateException("Недостатньо коштів на рахунку " + iban);
        }
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }
}