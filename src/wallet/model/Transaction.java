package wallet.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Everything about one transaction (FR-09, NFR-03): we keep the rate, fees and tax
 * that were used, so the operation can be recalculated identically later.
 * commissionRate / commissionAmount are null for normal transfers.
 */
public record Transaction(
        String reference,
        TransactionType type,
        String senderUsername,
        String receiverUsername,
        BigDecimal sourceAmount,
        Currency sourceCurrency,
        BigDecimal targetAmount,
        Currency targetCurrency,
        BigDecimal exchangeRateUsed,
        BigDecimal percentageFee,
        BigDecimal fixedFee,
        BigDecimal totalFee,
        BigDecimal taxRate,
        BigDecimal taxAmount,
        BigDecimal commissionRate,
        BigDecimal commissionAmount,
        BigDecimal senderDebit,
        BigDecimal receiverCredit,
        TransactionStatus status,
        LocalDateTime createdAt) {
}
