import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        runTask1LoanApprovalScenario();
        System.out.println("\n================================================================================\n");
        runTask2DeferredPaymentsScenario();
    }

    private static void runTask1LoanApprovalScenario() {
        EventLogger.reset();
        EventLogger.log("Main", "=== ЗАВДАННЯ 1: ПОГОДЖЕННЯ КРЕДИТУ (CHAIN OF RESPONSIBILITY) ===");

        ApprovalHandler creditManager = new CreditManagerHandler(50_000);
        ApprovalHandler branchManager = new BranchManagerHandler(500_000);
        ApprovalHandler creditCommittee = new CreditCommitteeHandler(5_000_000);
        ApprovalHandler board = new BoardHandler();

        creditManager.setNext(branchManager)
                .setNext(creditCommittee)
                .setNext(board);

        LoanRequest req1 = new LoanRequest("LN-01", "Іван Петренко", 30_000);
        LoanRequest req2 = new LoanRequest("LN-02", "Олена Коваль", 300_000);
        LoanRequest req3 = new LoanRequest("LN-03", "ТОВ 'Карпати-Агро'", 3_000_000);

        EventLogger.log("ClientPortal", "Подано заявки на 30 000, 300 000 та 3 000 000 грн.");
        creditManager.handle(req1);
        creditManager.handle(req2);
        creditManager.handle(req3);

        LoanRequest req4 = new LoanRequest("LN-04", "ПрАТ 'Буковина-Енерго'", 10_000_000);
        EventLogger.log("ClientPortal", "Подано заявку на 10 000 000 грн.");
        creditManager.handle(req4);

        EventLogger.log("Main", "Перебудовуємо ланцюг: додаємо SecurityService для сум понад 1 000 000 грн.");
        ApprovalHandler cm2 = new CreditManagerHandler(50_000);
        ApprovalHandler bm2 = new BranchManagerHandler(500_000);
        ApprovalHandler security = new SecurityServiceHandler(1_000_000);
        ApprovalHandler cc2 = new CreditCommitteeHandler(5_000_000);
        ApprovalHandler board2 = new BoardHandler();

        cm2.setNext(bm2)
                .setNext(security)
                .setNext(cc2)
                .setNext(board2);

        LoanRequest req3Retry = new LoanRequest("LN-03-R", "ТОВ 'Карпати-Агро'", 3_000_000);
        EventLogger.log("ClientPortal", "Повторно подано заявку на 3 000 000 грн через оновлений ланцюг.");
        cm2.handle(req3Retry);
    }

    private static void runTask2DeferredPaymentsScenario() {
        EventLogger.reset();
        EventLogger.log("Main", "=== ЗАВДАННЯ 2: ВІДКЛАДЕНІ ПЛАТЕЖІ (COMMAND) ===");

        BankAccount mainAcc = new BankAccount("UA110001", 50_000.0);
        BankAccount partnerAcc = new BankAccount("UA220002", 10_000.0);
        BankAccount depositAcc = new BankAccount("UA330003", 20_000.0);

        EventLogger.log("Account", "Початкові залишки: " + mainAcc.getIban() + " = " + mainAcc.getBalance()
                + " грн, " + depositAcc.getIban() + " = " + depositAcc.getBalance() + " грн");

        PaymentScheduler scheduler = new PaymentScheduler();

        PaymentCommand cmd1 = new TransferCommand("PAY-1", mainAcc, partnerAcc, 7_500.0, LocalDate.of(2026, 12, 5));
        PaymentCommand cmd2 = new UtilityPaymentCommand("PAY-2", mainAcc, "Чернівцігаз", 1_800.0, LocalDate.of(2026, 12, 5));
        PaymentCommand cmd3 = new DepositTopUpCommand("PAY-3", mainAcc, depositAcc, 12_000.0, LocalDate.of(2026, 12, 10));

        scheduler.enqueue(cmd1);
        scheduler.enqueue(cmd2);
        scheduler.enqueue(cmd3);
        scheduler.printQueueState("Стан черги після створення 3 платежів");

        scheduler.cancelPending("PAY-2");
        scheduler.printQueueState("Стан черги після скасування PAY-2");

        scheduler.executeDuePayments(LocalDate.of(2026, 12, 10));
        scheduler.printQueueState("Стан черги після виконання платежів");
        EventLogger.log("Account", "Залишок основного рахунку після виконання: " + mainAcc.getBalance() + " грн");

        scheduler.reverseExecuted("PAY-3");
        EventLogger.log("Account", "Залишок основного рахунку після сторнування PAY-3: " + mainAcc.getBalance() + " грн");

        scheduler.printJournal();
    }
}