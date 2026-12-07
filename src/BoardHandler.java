public class BoardHandler extends ApprovalHandler {
    @Override
    protected String getHandlerName() {
        return "Board";
    }

    @Override
    protected boolean canHandle(LoanRequest request) {
        return true;
    }

    @Override
    protected void process(LoanRequest request) {
        String note = request.isSecurityChecked() ? " [після перевірки СБ]" : "";
        request.markApproved("Правління банку" + note);
        EventLogger.log(getHandlerName(), "Фактично погодило заявку " + request.getId() + note);
    }
}