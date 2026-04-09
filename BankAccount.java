public class BankAccount {
    public enum AccountType { SAVINGS, CHECKING, LOAN, CREDIT }

    private String accountId;
    private String holderName;
    private AccountType accountType;
    private double balance;
    private String pin;
    private String createdDate;

    public BankAccount(String accountId, String holderName, AccountType accountType,
                       double initialDeposit, String pin, String createdDate) {
        this.accountId   = accountId;
        this.holderName  = holderName;
        this.accountType = accountType;
        this.balance     = initialDeposit;
        this.pin         = pin;
        this.createdDate = createdDate;
    }

    public boolean verifyPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) { balance -= amount; return true; }
        return false;
    }

    // Getters
    public String getAccountId()       { return accountId; }
    public String getHolderName()      { return holderName; }
    public AccountType getAccountType(){ return accountType; }
    public double getBalance()         { return balance; }
    public String getCreatedDate()     { return createdDate; }

    @Override
    public String toString() {
        return String.format("[%s] %-20s | %-8s | Balance: ₹%-12.2f | Since: %s",
                accountId, holderName, accountType, balance, createdDate);
    }
}
