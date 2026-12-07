public class CreditCommitteeHandler extends ApprovalHandler {
    private final double maxAmount;

    public CreditCommitteeHandler(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    protected String getHandlerName() {
        return "CreditCommittee";
    }

    @Override
    protected boolean canHandle(LoanRequest request) {
        return request.getAmount() <= maxAmount;
    }

    @Override
    protected void process(LoanRequest request) {
        String note = request.isSecurityChecked() ? " [після перевірки СБ]" : "";
        request.markApproved("Кредитний комітет" + note);
        EventLogger.log(getHandlerName(), "Фактично погодив заявку " + request.getId() + note);
    }
}