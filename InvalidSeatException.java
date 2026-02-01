/**
 * Exception class for handling invalid seat numbers in the airplane reservation system.
 * Inherits from the Java Exception class.
 */
public class InvalidSeatException extends Exception {

    /**
     * Default constructor for InvalidSeatException.
     */
    public InvalidSeatException() {
        super();
    }

    /**
     * Constructor with a message parameter.
     * @param message The error message to display.
     */
    public InvalidSeatException(String message) {
        super(message);
    }
}