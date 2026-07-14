package util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class MoneyUtils {
    private static final NumberFormat GBP = NumberFormat.getCurrencyInstance(Locale.UK);

    public static String format(BigDecimal amount) {
        return GBP.format(amount);
    }
}
