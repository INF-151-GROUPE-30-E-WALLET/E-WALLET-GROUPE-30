package wallet.exception;

import java.math.BigDecimal;

/** Thrown when the sender's balance cannot cover the total debit (FR-07). */
public class InsufficientFundsException extends WalletException {
    public InsufficientFundsException(BigDecimal available, BigDecimal required) {
        super("Insufficient balance. Available: " + available + ", required: " + required);
    }
}
