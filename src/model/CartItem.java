package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CartItem {
    private RideOption rideOption;
    private int quantity;

    public CartItem(RideOption rideOption, int quantity) {
        this.rideOption = rideOption;
        this.quantity = quantity;
    }

    public RideOption getRideOption() { return rideOption; }
    public int getQuantity() { return quantity; }

    public BigDecimal getGrossAmount() {
        return rideOption.getRide().getBasePrice()
                .multiply(BigDecimal.valueOf(quantity))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getDiscountAmount(double discountPercentage) {
        return getGrossAmount()
                .multiply(BigDecimal.valueOf(discountPercentage))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getSubtotal(double discountPercentage) {
        return getGrossAmount()
                .subtract(getDiscountAmount(discountPercentage))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
