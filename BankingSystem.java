import java.time.LocalDate;
import java.util.*;

/**
 * Banking System
 * Author: Pravinsankar A.G
 * Tech: Java OOP, Collections, ArrayList, Encapsulation, Enum
 *
 * Features:
 *  - Account Management (Open, View, Close)
 *  - Deposits & Withdrawals
 *  - Fund Transfers between accounts
 *  - Loan Management (Apply, Pay EMI)
 *  - Full Transaction History
 *  - Dashboard summary
 */
public class BankingSystem {

    private List<BankAccount> accounts = new ArrayList<>();
    private List<BankTransaction> transactions = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int accCounter  = 4;
    private int txnCounter  = 4;
    private int loanCounter = 2;

    // ─────────────────────────────────────────────
    // SEED DATA
    // ─────────────────────────────────────────────
    public BankingSystem() {
        accounts.add(new BankAccount("ACC001", "Pravinsankar A.G", BankAccount.AccountType.SAVINGS, 45000, "1234", "2024-01-15"));
        accounts.add(new BankAccount("ACC002", "Arun Kumar",        BankAccount.AccountType.CHECKING, 12500, "5678", "2024-03-20"));
        accounts.add(new BankAccount("ACC003", "Priya Devi",        BankAccount.AccountType.SAVINGS, 87000, "9012", "2023-11-10"));

        transactions.add(new BankTransaction("T001", "ACC001", BankTransaction.TxnType.CREDIT, 5000,  "Stipend",       "2026-04-01", 45000));
        transactions.add(new BankTransaction("T002", "ACC001", BankTransaction.TxnType.DEBIT,  500,   "ATM Withdrawal","2026-04-02", 44500));
        transactions.add(new BankTransaction("T003", "ACC002", BankTransaction.TxnType.CREDIT, 12500, "Salary",        "2026-04-01", 12500));

        loans.add(new Loan("L001", "ACC001", "Education", 50000, 2500));
        loans.get(0).payEmi(); // partial repayment demo — remaining = 47500
    }

    // ─────────────────────────────────────────────
    // MAIN MENU
    // ─────────────────────────────────────────────
    public void start() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         🏦 BANKING SYSTEM                ║");
        System.out.println("║         Pravinsankar A.G — Java          ║");
        System.out.println("╚══════════════════════════════════════════╝");

        while (true) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> accountMenu();
                case 2 -> depositMenu();
                case 3 -> withdrawMenu();
                case 4 -> transferMenu();
                case 5 -> loanMenu();
                case 6 -> viewHistory();
                case 7 -> printDashboard();
                case 0 -> { System.out.println("\n✅ Goodbye!"); return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n┌──────────────────────────────────┐");
        System.out.println("│              MAIN MENU            │");
        System.out.println("├──────────────────────────────────┤");
        System.out.println("│  1. 🏦 Account Management         │");
        System.out.println("│  2. 💵 Deposit                    │");
        System.out.println("│  3. 💸 Withdraw                   │");
        System.out.println("│  4. ↔  Fund Transfer              │");
        System.out.println("│  5. 📋 Loan Management            │");
        System.out.println("│  6. 📜 Transaction History        │");
        System.out.println("│  7. 📊 Dashboard                  │");
        System.out.println("│  0. 🚪 Exit                       │");
        System.out.println("└──────────────────────────────────┘");
    }

    // ─────────────────────────────────────────────
    // ACCOUNT MANAGEMENT
    // ─────────────────────────────────────────────
    private void accountMenu() {
        while (true) {
            System.out.println("\n── ACCOUNT MANAGEMENT ──");
            System.out.println("1. View All Accounts");
            System.out.println("2. Open New Account");
            System.out.println("3. Close Account");
            System.out.println("0. Back");
            int c = readInt("Choice: ");
            switch (c) {
                case 1 -> viewAccounts();
                case 2 -> openAccount();
                case 3 -> closeAccount();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void viewAccounts() {
        System.out.println("\n🏦 ALL ACCOUNTS (" + accounts.size() + " total)");
        System.out.println("─".repeat(80));
        if (accounts.isEmpty()) { System.out.println("No accounts found."); return; }
        accounts.forEach(System.out::println);
    }

    private void openAccount() {
        System.out.println("\n── OPEN NEW ACCOUNT ──");
        String name    = readString("Account Holder Name: ");
        System.out.println("Account Types: 1.SAVINGS  2.CHECKING  3.LOAN  4.CREDIT");
        int typeChoice = readInt("Choose type: ");
        BankAccount.AccountType type = switch (typeChoice) {
            case 2 -> BankAccount.AccountType.CHECKING;
            case 3 -> BankAccount.AccountType.LOAN;
            case 4 -> BankAccount.AccountType.CREDIT;
            default-> BankAccount.AccountType.SAVINGS;
        };
        double deposit = readDouble("Initial Deposit (₹, min ₹500): ");
        if (deposit < 500) { System.out.println("❌ Minimum deposit is ₹500."); return; }
        String pin = readString("Set 4-digit PIN: ");
        if (pin.length() != 4 || !pin.matches("\\d+")) { System.out.println("❌ PIN must be exactly 4 digits."); return; }

        String accId = "ACC" + String.format("%03d", accCounter++);
        String today = LocalDate.now().toString();
        accounts.add(new BankAccount(accId, name, type, deposit, pin, today));

        String txnId = "T" + String.format("%03d", txnCounter++);
        transactions.add(new BankTransaction(txnId, accId, BankTransaction.TxnType.CREDIT, deposit, "Initial Deposit", today, deposit));

        System.out.println("\n✅ Account Opened!");
        System.out.println("   Account No : " + accId);
        System.out.println("   Holder     : " + name);
        System.out.println("   Balance    : ₹" + deposit);
    }

    private void closeAccount() {
        System.out.println("\n── CLOSE ACCOUNT ──");
        viewAccounts();
        String accId = readString("Enter Account ID to close: ").toUpperCase();
        BankAccount acc = findAccount(accId);
        if (acc == null) { System.out.println("❌ Account not found."); return; }
        if (acc.getBalance() > 0) {
            System.out.printf("❌ Cannot close account with balance ₹%.2f. Withdraw first.%n", acc.getBalance());
            return;
        }
        boolean hasActiveLoans = loans.stream().anyMatch(l -> l.getAccountId().equals(accId) && l.getStatus() == Loan.LoanStatus.ACTIVE);
        if (hasActiveLoans) { System.out.println("❌ Cannot close account with active loans."); return; }
        accounts.remove(acc);
        System.out.println("✅ Account " + accId + " closed successfully.");
    }

    // ─────────────────────────────────────────────
    // DEPOSIT
    // ─────────────────────────────────────────────
    private void depositMenu() {
        System.out.println("\n── DEPOSIT ──");
        viewAccounts();
        String accId = readString("Enter Account ID: ").toUpperCase();
        BankAccount acc = findAccount(accId);
        if (acc == null) { System.out.println("❌ Account not found."); return; }

        double amount = readDouble("Amount to deposit (₹): ");
        if (amount <= 0) { System.out.println("❌ Invalid amount."); return; }
        String desc = readString("Description (press Enter to skip): ");
        if (desc.isEmpty()) desc = "Cash Deposit";

        acc.deposit(amount);
        String txnId = "T" + String.format("%03d", txnCounter++);
        transactions.add(new BankTransaction(txnId, accId, BankTransaction.TxnType.CREDIT,
                amount, desc, LocalDate.now().toString(), acc.getBalance()));

        System.out.printf("%n✅ Deposited ₹%.2f to %s. New Balance: ₹%.2f%n", amount, accId, acc.getBalance());
    }

    // ─────────────────────────────────────────────
    // WITHDRAW
    // ─────────────────────────────────────────────
    private void withdrawMenu() {
        System.out.println("\n── WITHDRAW ──");
        viewAccounts();
        String accId = readString("Enter Account ID: ").toUpperCase();
        BankAccount acc = findAccount(accId);
        if (acc == null) { System.out.println("❌ Account not found."); return; }

        double amount = readDouble("Amount to withdraw (₹): ");
        String desc = readString("Description (press Enter to skip): ");
        if (desc.isEmpty()) desc = "Cash Withdrawal";

        if (!acc.withdraw(amount)) {
            System.out.printf("❌ Insufficient balance. Available: ₹%.2f%n", acc.getBalance());
            return;
        }

        String txnId = "T" + String.format("%03d", txnCounter++);
        transactions.add(new BankTransaction(txnId, accId, BankTransaction.TxnType.DEBIT,
                amount, desc, LocalDate.now().toString(), acc.getBalance()));

        System.out.printf("%n✅ Withdrawn ₹%.2f from %s. New Balance: ₹%.2f%n", amount, accId, acc.getBalance());
    }

    // ─────────────────────────────────────────────
    // FUND TRANSFER
    // ─────────────────────────────────────────────
    private void transferMenu() {
        System.out.println("\n── FUND TRANSFER ──");
        viewAccounts();

        String fromId = readString("From Account ID: ").toUpperCase();
        BankAccount from = findAccount(fromId);
        if (from == null) { System.out.println("❌ Source account not found."); return; }

        String toId = readString("To Account ID: ").toUpperCase();
        if (fromId.equals(toId)) { System.out.println("❌ Cannot transfer to same account."); return; }
        BankAccount to = findAccount(toId);
        if (to == null) { System.out.println("❌ Destination account not found."); return; }

        double amount = readDouble("Amount (₹): ");
        String remark = readString("Remark (press Enter to skip): ");
        if (remark.isEmpty()) remark = "Fund Transfer";

        if (!from.withdraw(amount)) {
            System.out.printf("❌ Insufficient balance in %s. Available: ₹%.2f%n", fromId, from.getBalance());
            return;
        }
        to.deposit(amount);

        String today = LocalDate.now().toString();
        String t1 = "T" + String.format("%03d", txnCounter++);
        String t2 = "T" + String.format("%03d", txnCounter++);
        transactions.add(new BankTransaction(t1, fromId, BankTransaction.TxnType.DEBIT,  amount, "Transfer to " + toId + ": " + remark, today, from.getBalance()));
        transactions.add(new BankTransaction(t2, toId,   BankTransaction.TxnType.CREDIT, amount, "Transfer from " + fromId + ": " + remark, today, to.getBalance()));

        System.out.printf("%n✅ ₹%.2f transferred from %s to %s successfully!%n", amount, fromId, toId);
    }

    // ─────────────────────────────────────────────
    // LOAN MANAGEMENT
    // ─────────────────────────────────────────────
    private void loanMenu() {
        while (true) {
            System.out.println("\n── LOAN MANAGEMENT ──");
            System.out.println("1. View All Loans");
            System.out.println("2. Apply for Loan");
            System.out.println("3. Pay EMI");
            System.out.println("0. Back");
            int c = readInt("Choice: ");
            switch (c) {
                case 1 -> viewLoans();
                case 2 -> applyLoan();
                case 3 -> payEmi();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void viewLoans() {
        System.out.println("\n📋 ALL LOANS (" + loans.size() + " total)");
        System.out.println("─".repeat(100));
        if (loans.isEmpty()) { System.out.println("No loans."); return; }
        loans.forEach(System.out::println);
    }

    private void applyLoan() {
        System.out.println("\n── APPLY FOR LOAN ──");
        viewAccounts();
        String accId = readString("Account ID: ").toUpperCase();
        BankAccount acc = findAccount(accId);
        if (acc == null) { System.out.println("❌ Account not found."); return; }

        System.out.println("Loan Types: Education, Personal, Home, Vehicle, Business");
        String loanType = readString("Loan Type: ");
        double amount   = readDouble("Loan Amount (₹): ");
        double emi      = readDouble("Monthly EMI (₹): ");
        if (emi <= 0 || emi > amount) { System.out.println("❌ Invalid EMI."); return; }

        acc.deposit(amount);
        String loanId = "L" + String.format("%03d", loanCounter++);
        loans.add(new Loan(loanId, accId, loanType, amount, emi));

        String txnId = "T" + String.format("%03d", txnCounter++);
        transactions.add(new BankTransaction(txnId, accId, BankTransaction.TxnType.CREDIT,
                amount, loanType + " Loan Disbursed", LocalDate.now().toString(), acc.getBalance()));

        System.out.printf("%n✅ Loan %s approved! ₹%.2f credited to %s.%n", loanId, amount, accId);
    }

    private void payEmi() {
        System.out.println("\n── PAY LOAN EMI ──");
        List<Loan> activeLoans = loans.stream().filter(l -> l.getStatus() == Loan.LoanStatus.ACTIVE).toList();
        if (activeLoans.isEmpty()) { System.out.println("No active loans."); return; }
        activeLoans.forEach(System.out::println);

        String loanId = readString("Enter Loan ID: ").toUpperCase();
        Loan loan = loans.stream().filter(l -> l.getLoanId().equals(loanId)).findFirst().orElse(null);
        if (loan == null || loan.getStatus() == Loan.LoanStatus.CLOSED) {
            System.out.println("❌ Loan not found or already closed."); return;
        }

        BankAccount acc = findAccount(loan.getAccountId());
        if (acc == null) { System.out.println("❌ Account not found."); return; }
        double emi = Math.min(loan.getMonthlyEmi(), loan.getRemainingAmount());
        if (acc.getBalance() < emi) {
            System.out.printf("❌ Insufficient balance. Need ₹%.2f, have ₹%.2f%n", emi, acc.getBalance()); return;
        }

        acc.withdraw(emi);
        double paid = loan.payEmi();

        String txnId = "T" + String.format("%03d", txnCounter++);
        transactions.add(new BankTransaction(txnId, loan.getAccountId(), BankTransaction.TxnType.DEBIT,
                paid, "EMI Payment - " + loanId, LocalDate.now().toString(), acc.getBalance()));

        System.out.printf("%n✅ EMI ₹%.2f paid for %s.%n", paid, loanId);
        if (loan.getStatus() == Loan.LoanStatus.CLOSED)
            System.out.println("🎉 Loan fully repaid and closed!");
        else
            System.out.printf("   Remaining: ₹%.2f%n", loan.getRemainingAmount());
    }

    // ─────────────────────────────────────────────
    // TRANSACTION HISTORY
    // ─────────────────────────────────────────────
    private void viewHistory() {
        System.out.println("\n── TRANSACTION HISTORY ──");
        System.out.println("1. All Transactions");
        System.out.println("2. Filter by Account");
        int c = readInt("Choice: ");
        if (c == 2) {
            String accId = readString("Account ID: ").toUpperCase();
            System.out.println("\n📜 TRANSACTIONS FOR " + accId);
            System.out.println("─".repeat(110));
            transactions.stream()
                    .filter(t -> t.getAccountId().equals(accId))
                    .forEach(System.out::println);
        } else {
            System.out.println("\n📜 ALL TRANSACTIONS (" + transactions.size() + " total)");
            System.out.println("─".repeat(110));
            new ArrayList<>(transactions).stream()
                    .sorted(Comparator.comparing(BankTransaction::getDate).reversed())
                    .forEach(System.out::println);
        }
    }

    // ─────────────────────────────────────────────
    // DASHBOARD
    // ─────────────────────────────────────────────
    private void printDashboard() {
        double totalBalance = accounts.stream().mapToDouble(BankAccount::getBalance).sum();
        long activeLoans    = loans.stream().filter(l -> l.getStatus() == Loan.LoanStatus.ACTIVE).count();
        double loanExposure = loans.stream().filter(l -> l.getStatus() == Loan.LoanStatus.ACTIVE).mapToDouble(Loan::getRemainingAmount).sum();

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║             📊 DASHBOARD              ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  Total Accounts     : %-12d  ║%n", accounts.size());
        System.out.printf("║  Total Deposits     : ₹%-11.2f  ║%n", totalBalance);
        System.out.printf("║  Active Loans       : %-12d  ║%n", activeLoans);
        System.out.printf("║  Loan Exposure      : ₹%-11.2f  ║%n", loanExposure);
        System.out.printf("║  Total Transactions : %-12d  ║%n", transactions.size());
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ─────────────────────────────────────────────
    // HELPERS
    // ─────────────────────────────────────────────
    private BankAccount findAccount(String id) {
        return accounts.stream().filter(a -> a.getAccountId().equals(id)).findFirst().orElse(null);
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("❌ Enter a valid number."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("❌ Enter a valid number."); }
        }
    }

    // ─────────────────────────────────────────────
    // ENTRY POINT
    // ─────────────────────────────────────────────
    public static void main(String[] args) {
        new BankingSystem().start();
    }
}
