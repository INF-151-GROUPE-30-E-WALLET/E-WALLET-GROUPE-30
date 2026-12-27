package wallet.model;

import java.math.BigDecimal;
import wallet.exception.InsufficientFundsException;

/** One wallet = one owner + one currency + one balance. */
public class Wallet {

    private final String ownerUsername;
    private final Currency currency;
    private BigDecimal balance;

    public Wallet(String ownerUsername, Currency currency) {
        this.ownerUsername = ownerUsername;
        this.currency = currency;
        this.balance = new BigDecimal("0.00");
    }

    public String getOwnerUsername() { return ownerUsername; }
    public Currency getCurrency()    { return currency; }
    public BigDecimal getBalance()   { return balance; }

    public boolean canCover(BigDecimal amount) {
        return balance.compareTo(amount) >= 0;
    }

    public void debit(BigDecimal amount) {
        if (!canCover(amount)) {
            throw new InsufficientFundsException(balance, amount);
        }
        balance = balance.subtract(amount);
    }

    public void credit(BigDecimal amount) {
        balance = balance.add(amount);
    }
}
