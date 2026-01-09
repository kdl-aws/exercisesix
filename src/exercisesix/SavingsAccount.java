package exercisesix;

public class SavingsAccount extends AbstractBankAccount {
    /** Cardholder's account name. */
    private String ownerName;

    /**
     * Sets the account name of the savings account.
     * @param newOwner : account name
     */
    public void setOwnerName(final String newOwner) {
        this.ownerName = newOwner;
    }

    /**
     * Returns the current owner name.
     * @return current owner
     */
    public String getOwnerName() {
        return this.ownerName;
    }

    /**
     * Creates a new savings account.
     * @param newOwner : account name
     */
    public SavingsAccount(final String newOwner) {
        setOwnerName(newOwner);
        System.out.println(newOwner);
    }

    /**
     * Overrides toString function to display owner name and balance.
     */
    @Override
    public String toString() {
        return "Account name: " + getOwnerName() + "\t\t\t" +
                "Balance: Php " + getBalance();
    }
}
