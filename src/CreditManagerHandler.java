public class CreditManagerHandler extends ApprovalHandler {
    private final double maxAmount;

    public CreditManagerHandler(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    protected String getHandlerName() {
        return "CreditManager";
    }

    @Override
    protected boolean canHandle(LoanRequest request) {
        return request.getAmount() <= maxAmount;
    }

    @Override
    protected void process(LoanRequest request) {
        request.markApproved("Кредитний менеджер (до " + (long) maxAmount + " грн)");
        EventLogger.log(getHandlerName(), "Фактично погодив заявку " + request.getId());
    }
}