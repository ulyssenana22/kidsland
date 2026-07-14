package util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PriceCalculator {
    private PriceCalculator() {}

    public static BigDecimal applyDiscount(BigDecimal price, double discountPercentage) {
        BigDecimal discount = price.multiply(BigDecimal.valueOf(discountPercentage))
                                   .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.subtract(discount);
    }
}
