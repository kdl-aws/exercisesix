package exercisesix;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankAccountManager {
    //some documentations have typo, might hinder communication
    /** A hashmap that maps the bank account with the account id. */
    private Map<Integer, BankAccount> accounts = new HashMap<>();
    /** ID that is used to map the account. */
    private int nextAccountId;

    /**
     * Creates a new bank account manager.
     */
    public BankAccountManager() {
        setAccounts(new HashMap<Integer, BankAccount>());
        setNextAccountId(1);
    }


    /**
     * Sets the accounts hashmap.
     * @param accountsMap : the accounts hashmap.
     */
    public void setAccounts(final Map<Integer, BankAccount> accountsMap) {
        this.accounts = accountsMap;
    }

    /**
     * Sets the next account id.
     * @param newAccountId : the account id of the next user.
     */
    public void setNextAccountId(final int newAccountId) {
        this.nextAccountId = newAccountId;
    }

    /**
     * Retrieves the accounts hashmap.
     * @return hashmap containing all accounts
     */
    public Map<Integer, BankAccount> getAccounts() {
        return accounts;
    }

    /**
     * Retrieves the next account id.
     * @return next account id.
     */
    public int getNextAccountId() {
        return nextAccountId;
    }

    /**
     * Increments the next account id.
     */
    public void incrementAccountId() {
        setNextAccountId(getNextAccountId() + 1);
    }

    /**
     * Adds a new account to the list of bank accounts.
     * @param newAccount : the account to be added
     */
    public void addAccount(final BankAccount newAccount) {
        getAccounts().put(getNextAccountId(), newAccount);
        incrementAccountId();
    }

    /**
     * Retrieves an account through the account ID.
     * @param accountID : id number of the account
     * @return bank account with the account id
     */
    public BankAccount getAccount(final int accountID)
           throws NullPointerException {
        if (accounts.get(accountID) == null) {
            throw new NullPointerException("Account does not exist!");
        }
        return accounts.get(accountID);
    }

    /**
     * Prints a list of accounts and their balances.
     */
    public void listAccounts() {
        System.out.println("Here is a list of the accounts "
                + "and their balances:");
        System.out.println();
        //"Current Balance: Php 0.00" is printed before the list of account names

        for (int accountNumber : this.accounts.keySet()) {
            System.out.println(this.getAccount(accountNumber).toString());
        }
    }

    /**
     * Filters transactions that exceeds a certain amount.
     * @param amount : amount to be compared to
     * @param txList : transaction list
     * @return filtered transaction
     * @throws InvalidAmountException
     */
    public List<Transaction> filterTransactionsAbove(final double amount,
            final List<Transaction> txList) throws InvalidAmountException {
        if (amount < 0) {
            throw new InvalidAmountException("Amount for filtering"
                    + "should be positive!");
        }
        //This class still needs checkstyle formatting
        return txList.stream()
                .filter(a -> a.getAmount() >= amount)
                .toList();
    }

    /**
     * Sorts transactiions by account.
     * @param txList : transaction list
     * @return filtered transaction
     */
    public List<Transaction> sortTransactionsByAmount(final
            List<Transaction> txList) {
        return txList.stream()
                .sorted((a, b) -> Double.compare(a.getAmount(), b.getAmount()))
                .toList();
    }

    /**
     * Prints all the transactions from a given transaction list.
     * @param txList : transaction list
     */
    public void printTransactions(final List<Transaction> txList) {
        for (Transaction i : txList) {
            System.out.print("Transaction: " + i.getType());
            System.out.println("\t\t\t Amount: Php " + i.getAmount());
        }
    }

    /**
     * The main function.
     * @param args
     */
    public static void main(final String[] args) {
        /* Initialize the variable. */
        int fiveHundred = 500;

        /* Create a bank account manager. */
        BankAccountManager magicBank = new BankAccountManager();

        /* Add an account to be managed by the account manager. */
        SavingsAccount joshuaAccount = new SavingsAccount("Joshua");
        magicBank.addAccount(joshuaAccount);
        magicBank.listAccounts();

        /* Test deposit function. */
        System.out.println("\n Tests 1 and 2 ---------------------------");
        try {
            joshuaAccount.deposit(fiveHundred * 2);
            joshuaAccount.deposit(fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("\n Test 3 ---------------------------");
        try {
            joshuaAccount.deposit(-fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
        }

        /* Test withdraw function. */

        System.out.println("\n Tests 4 and 5 ---------------------------");
        try {
            joshuaAccount.withdraw(fiveHundred);
            joshuaAccount.withdraw(fiveHundred + fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }

        System.out.println("\n Test 6 ---------------------------");
        try {
            joshuaAccount.withdraw(-fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }

        /* Test freeze function. */
        
        System.out.println("\n Test 7 ---------------------------");
        joshuaAccount.freezeAccount();


        System.out.println("\n Test 8 ---------------------------");
        try {
            joshuaAccount.withdraw(fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }
        
        System.out.println("\n Test 9 ---------------------------");
        try {
            joshuaAccount.deposit(fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }

        /* Test get balance functions. */
        System.out.println("\n Tests 10 and 11 ---------------------------");
        System.out.println(joshuaAccount.getBalance());
        joshuaAccount.printBalance();

        List<Transaction> transHist = joshuaAccount.getTransactionHistory();
        List<Transaction> filteredHist1 = new ArrayList<>();
        List<Transaction> filteredHist2 = new ArrayList<>();
        
        /* Test filter transactions. */
        System.out.println("\n Test 12 ---------------------------");
        try {
            filteredHist1 =
                    magicBank.filterTransactionsAbove(fiveHundred, transHist);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }

        System.out.println("\n Test 13 ---------------------------");
        magicBank.printTransactions(filteredHist1);

        System.out.println();
        
        System.out.println("\n Test 14 ---------------------------");

        try {
            filteredHist2 =
                    magicBank.filterTransactionsAbove(-fiveHundred, transHist);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }

        /* Test sorting transactions. */
        System.out.println("\n Test 15 ---------------------------");
        
        try {
            filteredHist2 =
                    magicBank.sortTransactionsByAmount(transHist);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }

        System.out.println("\n Test 16 ---------------------------");
        magicBank.printTransactions(filteredHist2);

        System.out.println();

        /* Test getting invalid account. */
        System.out.println("\n Test 17 ---------------------------");
        try {
            magicBank.getAccount(fiveHundred);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println();
        }
    }

}
