public class InvalidCountryException extends Exception {

    public InvalidCountryException() {
        super();
    }

    public InvalidCountryException(String message) {
        super(message);
    }

    public InvalidCountryException(String message, Throwable cause) {
        super(message, cause);
    }
}
