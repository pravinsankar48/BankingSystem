# 🏦 Banking System
**Author:** Pravinsankar A.G  
**Tech:** Java · OOP · ArrayList · Enum · Collections

## Features
- 🏦 Account Management — Open, View, Close accounts (Savings/Checking/Loan/Credit)
- 💵 Deposits — with description
- 💸 Withdrawals — with balance validation
- ↔  Fund Transfers — between any two accounts
- 📋 Loan Management — Apply, view and pay monthly EMI
- 📜 Transaction History — filter by account
- 📊 Dashboard — live stats

## How to Run

```bash
cd src
javac BankAccount.java BankTransaction.java Loan.java BankingSystem.java
java BankingSystem
```

## Project Structure
```
BankingSystem/
└── src/
    ├── BankAccount.java     # Account model (Savings, Checking, Loan, Credit)
    ├── BankTransaction.java # Transaction record (Credit / Debit)
    ├── Loan.java            # Loan model with EMI payment logic
    └── BankingSystem.java   # Main app & full menu system
```

## Concepts Used
- Object-Oriented Programming (Classes, Encapsulation, Enum)
- Java Collections — `ArrayList`, `Stream`, `filter()`, `mapToDouble()`
- `java.time.LocalDate` for transaction dates
- Console-based menu-driven UI with input validation
