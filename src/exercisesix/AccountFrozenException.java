package exercisesix;

@SuppressWarnings("serial")
public class AccountFrozenException extends Exception {
    /**
     * Throws an account frozen exception.
     * @param errorMsg : message to be displayed
     */
    public AccountFrozenException(final String errorMsg) {
        super(errorMsg);
    }
}