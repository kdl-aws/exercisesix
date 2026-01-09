package exercisesix;

@SuppressWarnings("serial")
public class InsufficientFundsException extends Exception {

    /**
     * Throws an insufficient funds exception.
     * @param errorMsg : message to be displayed
     */
    public InsufficientFundsException(final String errorMsg) {
        super(errorMsg);
    }
}