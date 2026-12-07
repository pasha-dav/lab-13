import java.time.LocalDate;

public class DepositTopUpCommand implements PaymentCommand {
    private final String id;
    private final BankAccount mainAccount;
    private final BankAccount depositAccount;
    private final double amount;
    private final LocalDate scheduledDate;

    public DepositTopUpCommand(String id, BankAccount mainAccount, BankAccount depositAccount, double amount, LocalDate scheduledDate) {
        this.id = id;
        this.mainAccount = mainAccount;
        this.depositAccount = depositAccount;
        this.amount = amount;
        this.scheduledDate = scheduledDate;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return "Поповнення депозиту " + depositAccount.getIban() + " на " + amount + " грн";
    }

    @Override
    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    @Override
    public void execute() {
        mainAccount.withdraw(amount);
        depositAccount.deposit(amount);
        EventLogger.log(id, "Поповнено депозит на " + amount + " грн. Залишок основного рахунку: " + mainAccount.getBalance() + " грн");
    }

    @Override
    public void reverse() {
        depositAccount.withdraw(amount);
        mainAccount.deposit(amount);
        EventLogger.log(id, "СТОРНОВАНО поповнення депозиту на " + amount + " грн. Залишок основного рахунку: " + mainAccount.getBalance() + " грн");
    }
}