public class LoanRequest {
    private final String id;
    private final String clientName;
    private final double amount;
    private boolean securityChecked;
    private boolean approved;
    private String approvedBy;

    public LoanRequest(String id, String clientName, double amount) {
        this.id = id;
        this.clientName = clientName;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isSecurityChecked() {
        return securityChecked;
    }

    public void setSecurityChecked(boolean securityChecked) {
        this.securityChecked = securityChecked;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void markApproved(String approver) {
        this.approved = true;
        this.approvedBy = approver;
    }

    @Override
    public String toString() {
        String status = approved ? "ПОГОДЖЕНО (" + approvedBy + ")" : "НЕ ПОГОДЖЕНО";
        return "Заявка " + id + " [" + clientName + ", " + amount + " грн] -> " + status;
    }
}