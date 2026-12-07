public class SecurityServiceHandler extends ApprovalHandler {
    private final double thresholdAmount;

    public SecurityServiceHandler(double thresholdAmount) {
        this.thresholdAmount = thresholdAmount;
    }

    @Override
    protected String getHandlerName() {
        return "SecurityService";
    }

    @Override
    protected boolean canHandle(LoanRequest request) {
        return false;
    }

    @Override
    protected void process(LoanRequest request) {
    }

    @Override
    public void handle(LoanRequest request) {
        EventLogger.log(getHandlerName(), "Отримано " + request);
        if (request.getAmount() > thresholdAmount) {
            request.setSecurityChecked(true);
            EventLogger.log(getHandlerName(), "Фактично виконав перевірку СБ для суми понад " + (long) thresholdAmount + " грн.");
        } else {
            EventLogger.log(getHandlerName(), "Сума не перевищує поріг СБ — перевірка не потрібна.");
        }

        if (getNext() != null) {
            EventLogger.log(getHandlerName(), "Передаю заявку " + request.getId() + " далі до " + getNext().getHandlerName());
            getNext().handle(request);
        }
    }
}