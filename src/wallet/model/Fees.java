package wallet.model;

import java.math.BigDecimal;

/**
 * A "record" is a short way to write a class that only holds data.
 * Java creates the constructor and getters (percentageFee(), fixedFee()) for us.
 */
public record Fees(BigDecimal percentageFee, BigDecimal fixedFee) {

    public BigDecimal total() {
        return percentageFee.add(fixedFee);
    }
}
