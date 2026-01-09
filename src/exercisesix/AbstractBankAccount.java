package exercisesix;

import java.util.ArrayList;
import java.util.List;


public abstract class AbstractBankAccount implements BankAccount {
    /** Current account balance. */
    private double balance;
    /** Frozen status of the account. */
    private boolean isFrozen;
    /** The current transaction history. */
    private List<Transaction> transactionHistory =
            new ArrayList<Transaction>();

    /**
     * Retrieves the current balance of the current account.
     * @return balance: current account balance
     */
    public double getBalance() {
        return this.balance;
    }

    /**
     * Prints the current balance of the current account.
     */
    public void printBalance() {
        System.out.println("Current Balance: Php " + this.balance);
    }

    /**
     * Sets a new balance to the current account.
     * @param newBalance : new account balance
     */
    public void setBalance(final double newBalance) {
        this.balance = newBalance;
    }
    
    /**
     * Retrieves the current transaction history.
     * @return the current transaction history.
     */
    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    /**
     * Clear the transaction history.
     */
    public void clearTransactionHistory() {
        this.transactionHistory = new ArrayList<Transaction>();
    }
    
    /**
     * Adds a new transaction to the transaction list.
     * @param newTransaction : transaction to be added
     */
    public void addTransaction(final Transaction newTransaction) {
        this.transactionHistory.add(newTransaction);
    }

    /**
     * Checks if the current bank account is frozen.
     * @return isFrozen: frozen status
     */
    public boolean isFrozen() {
        if (isFrozen) {
            System.out.println("True.");
        } else {
            System.out.println("False.");
        }
        return this.isFrozen;
    }

    /**
     * Freezes the current account.
     * You can't deposit and withdraw from frozen accounts.
     */
    public void freezeAccount() {
        this.isFrozen = true;
        System.out.println("Account has been frozen.");
    }

    /**
     * Thaws the current account.
     */
    public void unfreezeAccount() {
        this.isFrozen = false;
        System.out.println("Account has been unfrozen.");
    }

    /**
     * Deposits some money to the bank account IF the account is not frozen.
     * Otherwise, the operation fails.
     * @param amount : amount to be deposited
     */
    public void deposit(final double amount)
            throws InvalidAmountException, AccountFrozenException {
        if (this.isFrozen) {
            throw new AccountFrozenException("Account is frozen! "
                    + "Cannot deposit.");
        } else {
            if (amount > 0) {
                double currBalance = this.balance;
                setBalance(currBalance + amount);
                Transaction thisTransaction = new Transaction("deposit",
                        amount);
                addTransaction(thisTransaction);
                System.out.printf("Deposited: Php %.2f.\n", amount);
            } else {
                throw new InvalidAmountException("The deposit amount "
                        + "must be greater than zero!");
            }
        }
    }

    /**
     * Withdraws some money from the bank account IF the account is not frozen.
     * Otherwise, the operation fails.
     * @param amount : amount to be withdrawn
     */
    public void withdraw(final double amount)  throws InvalidAmountException,
    InsufficientFundsException, AccountFrozenException {
        if (this.isFrozen) {
            throw new AccountFrozenException("Account is frozen! "
                    + "Cannot withdraw.");
        } else {
            double currBalance = this.balance;
            if (amount <= 0) {
                throw new InvalidAmountException("The withdrawn amount "
                        + "must be greater than zero!");
            } else if (amount <= currBalance) {
                setBalance(currBalance - amount);
                Transaction thisTransaction = new Transaction("withdraw",
                        amount);
                addTransaction(thisTransaction);
                System.out.printf("Withdrawn: Php %.2f.\n", amount);
            } else {
                throw new InsufficientFundsException("Insufficient balance! "
                        + "Cannot withdraw!");
            }
        }
    }

    /**
     * Overrides toString function to display balance.
     */
    @Override
    public String toString() {
        return "Balance: Php " + getBalance();
    }
}
