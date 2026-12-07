public abstract class ApprovalHandler {
    private ApprovalHandler next;

    public ApprovalHandler setNext(ApprovalHandler next) {
        this.next = next;
        return next;
    }

    protected ApprovalHandler getNext() {
        return next;
    }

    public void handle(LoanRequest request) {
        EventLogger.log(getHandlerName(), "Отримано " + request);
        if (canHandle(request)) {
            process(request);
        } else if (next != null) {
            EventLogger.log(getHandlerName(), "Ліміт не підходить — передаю далі до " + next.getHandlerName());
            next.handle(request);
        } else {
            EventLogger.log(getHandlerName(), "Наступного обробника немає. Заявка " + request.getId() + " не погоджена.");
        }
    }

    protected abstract String getHandlerName();

    protected abstract boolean canHandle(LoanRequest request);

    protected abstract void process(LoanRequest request);
}