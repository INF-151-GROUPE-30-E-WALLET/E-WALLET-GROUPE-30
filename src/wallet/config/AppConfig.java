package wallet.config;

import java.math.BigDecimal;

/**
 * Configurable parameters (section 5 of the cahier des charges).
 * For now the values live in memory. Later (MySQL phase) they will be read
 * from the table app_config, and no other class will need to change.
 */
public class AppConfig {

    private BigDecimal feePercent = new BigDecimal("0.025");         // 2.5 %
    private BigDecimal fixedFeeXaf = new BigDecimal("100");          // 100 XAF
    private BigDecimal taxRate = new BigDecimal("0.1925");           // 19.25 %
    private BigDecimal merchantCommission = new BigDecimal("0.01");  // 1 %

    public BigDecimal getFeePercent()         { return feePercent; }
    public BigDecimal getFixedFeeXaf()        { return fixedFeeXaf; }
    public BigDecimal getTaxRate()            { return taxRate; }
    public BigDecimal getMerchantCommission() { return merchantCommission; }
}
