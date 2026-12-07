import java.time.LocalDate;
import java.util.*;

public class PaymentScheduler {
    private final List<PaymentCommand> pendingQueue = new ArrayList<PaymentCommand>();
    private final Map<String, PaymentCommand> executedById = new LinkedHashMap<String, PaymentCommand>();
    private final List<String> journal = new ArrayList<String>();

    public void enqueue(PaymentCommand command) {
        pendingQueue.add(command);
        String msg = "Додано в чергу [" + command.getId() + "] " + command.getTitle() + " на дату " + command.getScheduledDate();
        journal.add(msg);
        EventLogger.log("PaymentScheduler", msg);
    }

    public boolean cancelPending(String commandId) {
        Iterator<PaymentCommand> it = pendingQueue.iterator();
        while (it.hasNext()) {
            PaymentCommand cmd = it.next();
            if (cmd.getId().equals(commandId)) {
                it.remove();
                String msg = "СКАСОВАНО ДО ВИКОНАННЯ [" + cmd.getId() + "] " + cmd.getTitle();
                journal.add(msg);
                EventLogger.log("PaymentScheduler", msg);
                return true;
            }
        }
        return false;
    }

    public void executeDuePayments(LocalDate currentDate) {
        EventLogger.log("PaymentScheduler", "Перевірка черги платежів станом на дату " + currentDate);
        Iterator<PaymentCommand> it = pendingQueue.iterator();
        while (it.hasNext()) {
            PaymentCommand cmd = it.next();
            if (!cmd.getScheduledDate().isAfter(currentDate)) {
                EventLogger.log("PaymentScheduler", "Передає команду [" + cmd.getId() + "] на виконання");
                cmd.execute();
                executedById.put(cmd.getId(), cmd);
                it.remove();
                String msg = "ВИКОНАНО [" + cmd.getId() + "] " + cmd.getTitle() + " (дата " + currentDate + ")";
                journal.add(msg);
            }
        }
    }

    public void reverseExecuted(String commandId) {
        PaymentCommand cmd = executedById.get(commandId);
        if (cmd == null) {
            EventLogger.log("PaymentScheduler", "Неможливо сторнувати платіж " + commandId);
            return;
        }
        EventLogger.log("PaymentScheduler", "Запущено сторнування [" + commandId + "]");
        cmd.reverse();
        String msg = "СТОРНОВАНО [" + cmd.getId() + "] " + cmd.getTitle();
        journal.add(msg);
    }

    public void printQueueState(String label) {
        List<String> items = new ArrayList<String>();
        for (PaymentCommand c : pendingQueue) {
            items.add(c.getId() + "@" + c.getScheduledDate());
        }
        EventLogger.log("PaymentScheduler", label + " (в черзі: " + pendingQueue.size() + "): " + items);
    }

    public void printJournal() {
        EventLogger.log("Journal", "=== ЖУРНАЛ ОПЕРАЦІЙ ===");
        for (String entry : journal) {
            EventLogger.log("Journal", entry);
        }
    }
}