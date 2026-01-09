package exercisesix;

public class Transaction {
    /** Type of transaction. */
    private String type;
    /** Amount of money in this transaction. */
    private double amount;

    /**
     * Initializes the type and amount of each transaction.
     * @param transType : type of transaction
     * @param transAmount : amount of transaction
     */
    public Transaction(final String transType, final double transAmount) {
        setType(transType);
        setAmount(transAmount);
    }

    /**
     * Returns the type of transaction.
     * @return transaction type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of transaction.
     * @param transType : type of transaction
     */
    public void setType(final String transType) {
        this.type = transType;
    }

    /**
     * Returns the transaction amount.
     * @return transaction amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Sets the transaction amount.
     * @param transAmount : transaction amount
     */
    public void setAmount(final double transAmount) {
        this.amount = transAmount;
    }
}
