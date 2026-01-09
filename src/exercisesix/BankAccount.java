package exercisesix;

import java.util.List;


public interface BankAccount {
    /**
     * Deposits some money to the bank account.
     * @param amount : amount to be deposited
     */
    void deposit(double amount) throws InvalidAmountException,
    AccountFrozenException;

    /**
     * Withdraws some money from the bank account.
     * @param amount : amount to be withdrawn
     */
    void withdraw(double amount) throws InvalidAmountException,
    InsufficientFundsException, AccountFrozenException;

    /**
     * Retrieves the current balance of the current account.
     * @return currentBalance
     */
    double getBalance();

    /**
     * Checks if the current bank account is frozen.
     * @return frozen status
     */
    boolean isFrozen();

    /**
     * Retrieves the whole transaction history.
     * @return transactionHistory
     */
    List<Transaction> getTransactionHistory();

    /**
     * Freezes the bank account.
     */
    void freezeAccount();

    /**
     * Unfreezes the bank account.
     */
    void unfreezeAccount();
}