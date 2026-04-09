public class BankTransaction {
    public enum TxnType { CREDIT, DEBIT }

    private String txnId;
    private String accountId;
    private TxnType type;
    private double amount;
    private String description;
    private String date;
    private double balanceAfter;

    public BankTransaction(String txnId, String accountId, TxnType type,
                           double amount, String description, String date, double balanceAfter) {
        this.txnId        = txnId;
        this.accountId    = accountId;
        this.type         = type;
        this.amount       = amount;
        this.description  = description;
        this.date         = date;
        this.balanceAfter = balanceAfter;
    }

    // Getters
    public String getTxnId()       { return txnId; }
    public String getAccountId()   { return accountId; }
    public TxnType getType()       { return type; }
    public double getAmount()      { return amount; }
    public String getDescription() { return description; }
    public String getDate()        { return date; }
    public double getBalanceAfter(){ return balanceAfter; }

    @Override
    public String toString() {
        String sign = type == TxnType.CREDIT ? "+" : "-";
        return String.format("[%s] Acc: %-7s | %-6s | %-25s | %s₹%-10.2f | Balance: ₹%.2f | %s",
                txnId, accountId, type, description, sign, amount, balanceAfter, date);
    }
}
