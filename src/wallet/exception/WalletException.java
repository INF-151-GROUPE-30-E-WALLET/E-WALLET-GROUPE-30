package wallet.exception;

/** Base error of our application. The message is shown to the user. */
public class WalletException extends RuntimeException {
    public WalletException(String message) {
        super(message);
    }
}
