package exercisesix;

@SuppressWarnings("serial")
public class InvalidAmountException extends Exception {

    /**
     * Throws an invalid amount exception.
     * @param errorMsg : message to be displayed
     */
    public InvalidAmountException(final String errorMsg) {
        super(errorMsg);
    }
}