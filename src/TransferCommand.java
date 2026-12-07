import java.time.LocalDate;

public class TransferCommand implements PaymentCommand {
    private final String id;
    private final BankAccount sourceAccount;
    private final BankAccount targetAccount;
    private final double amount;
    private final LocalDate scheduledDate;

    public TransferCommand(String id, BankAccount sourceAccount, BankAccount targetAccount, double amount, LocalDate scheduledDate) {
        this.id = id;
        this.sourceAccount = sourceAccount;
        this.targetAccount = targetAccount;
        this.amount = amount;
        this.scheduledDate = scheduledDate;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return "Переказ " + amount + " грн з " + sourceAccount.getIban() + " на " + targetAccount.getIban();
    }

    @Override
    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    @Override
    public void execute() {
        sourceAccount.withdraw(amount);
        targetAccount.deposit(amount);
        EventLogger.log(id, "Виконано переказ " + amount + " грн. Залишок " + sourceAccount.getIban() + ": " + sourceAccount.getBalance() + " грн");
    }

    @Override
    public void reverse() {
        targetAccount.withdraw(amount);
        sourceAccount.deposit(amount);
        EventLogger.log(id, "СТОРНОВАНО переказ " + amount + " грн. Залишок " + sourceAccount.getIban() + ": " + sourceAccount.getBalance() + " грн");
    }
}