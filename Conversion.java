import java.math.BigDecimal;
import java.math.RoundingMode;

public class Conversion {

    public static BigDecimal convertir(BigDecimal montant, BigDecimal taux) {
        return montant.multiply(taux).setScale(2, RoundingMode.HALF_UP);
    }
}
