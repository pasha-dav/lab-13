import java.time.LocalDate;

public class UtilityPaymentCommand implements PaymentCommand {
    private final String id;
    private final BankAccount account;
    private final String provider;
    private final double amount;
    private final LocalDate scheduledDate;

    public UtilityPaymentCommand(String id, BankAccount account, String provider, double amount, LocalDate scheduledDate) {
        this.id = id;
        this.account = account;
        this.provider = provider;
        this.amount = amount;
        this.scheduledDate = scheduledDate;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return "Комунальний платіж " + amount + " грн (" + provider + ")";
    }

    @Override
    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    @Override
    public void execute() {
        account.withdraw(amount);
        EventLogger.log(id, "Сплачено " + amount + " грн (" + provider + "). Залишок " + account.getIban() + ": " + account.getBalance() + " грн");
    }

    @Override
    public void reverse() {
        account.deposit(amount);
        EventLogger.log(id, "СТОРНОВАНО комунальний платіж " + amount + " грн (" + provider + "). Залишок " + account.getIban() + ": " + account.getBalance() + " грн");
    }
}