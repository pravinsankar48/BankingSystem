public class Loan {
    public enum LoanStatus { ACTIVE, CLOSED }

    private String loanId;
    private String accountId;
    private String loanType;
    private double totalAmount;
    private double remainingAmount;
    private double monthlyEmi;
    private LoanStatus status;

    public Loan(String loanId, String accountId, String loanType,
                double amount, double monthlyEmi) {
        this.loanId          = loanId;
        this.accountId       = accountId;
        this.loanType        = loanType;
        this.totalAmount     = amount;
        this.remainingAmount = amount;
        this.monthlyEmi      = monthlyEmi;
        this.status          = LoanStatus.ACTIVE;
    }

    /**
     * Pay one EMI installment.
     * @return actual amount paid
     */
    public double payEmi() {
        if (status == LoanStatus.CLOSED) return 0;
        double payment = Math.min(monthlyEmi, remainingAmount);
        remainingAmount -= payment;
        if (remainingAmount <= 0) { remainingAmount = 0; status = LoanStatus.CLOSED; }
        return payment;
    }

    // Getters
    public String getLoanId()          { return loanId; }
    public String getAccountId()       { return accountId; }
    public String getLoanType()        { return loanType; }
    public double getTotalAmount()     { return totalAmount; }
    public double getRemainingAmount() { return remainingAmount; }
    public double getMonthlyEmi()      { return monthlyEmi; }
    public LoanStatus getStatus()      { return status; }

    @Override
    public String toString() {
        return String.format("[%s] Acc: %-7s | %-10s | Total: ₹%-10.2f | Remaining: ₹%-10.2f | EMI: ₹%-8.2f | %s",
                loanId, accountId, loanType, totalAmount, remainingAmount, monthlyEmi, status);
    }
}
