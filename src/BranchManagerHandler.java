public class BranchManagerHandler extends ApprovalHandler {
    private final double maxAmount;

    public BranchManagerHandler(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    protected String getHandlerName() {
        return "BranchManager";
    }

    @Override
    protected boolean canHandle(LoanRequest request) {
        return request.getAmount() <= maxAmount;
    }

    @Override
    protected void process(LoanRequest request) {
        request.markApproved("Керівник відділення (до " + (long) maxAmount + " грн)");
        EventLogger.log(getHandlerName(), "Фактично погодив заявку " + request.getId());
    }
}