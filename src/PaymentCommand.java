import java.time.LocalDate;

public interface PaymentCommand {
    String getId();

    String getTitle();

    LocalDate getScheduledDate();

    void execute();

    void reverse();
}