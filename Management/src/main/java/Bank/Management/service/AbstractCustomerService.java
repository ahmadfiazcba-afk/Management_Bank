package Bank.Management.service;

import Bank.Management.dto.TransactionDTO;

public abstract class AbstractCustomerService {

    protected abstract double getBalance();
    protected abstract void updateBalance(double newBalance);
    protected abstract void printCustomer();
    public abstract void deleteCustomer();
    protected abstract boolean saveCustomer();
    public abstract String getId();

    public boolean addCustomer() {
        return saveCustomer();
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0");
        }

        double newBalance = getBalance() + amount;
        updateBalance(newBalance);

        TransactionService.addTransaction(
                new TransactionDTO(
                        getId(),
                        getId(),
                        amount,
                        "DEPOSIT",
                        "FI",
                        "N/A"
                )
        );

        System.out.println("Deposited: " + amount + ", New Balance: " + newBalance);
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be greater than 0");
        }

        double balance = getBalance();

        if (amount > balance) {
            throw new RuntimeException("Insufficient balance");
        }

        double newBalance = balance - amount;
        updateBalance(newBalance);

        TransactionService.addTransaction(
                new TransactionDTO(
                        getId(),
                        getId(),
                        amount,
                        "WITHDRAW",
                        "FI",
                        "N/A"
                )
        );

        System.out.println("Withdrew: " + amount + ", New Balance: " + newBalance);
    }

    public void showBalance() {
        printCustomer();
    }
}