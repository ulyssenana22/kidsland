package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Discount {
    private int discountId;
    private String memberType;
    private BigDecimal discountPercentage;
    private String description;
    private LocalDate validFrom;
    private LocalDate validTo;

    public Discount() {}

    public Discount(int discountId, String memberType, BigDecimal discountPercentage,
                    String description, LocalDate validFrom, LocalDate validTo) {
        this.discountId = discountId;
        this.memberType = memberType;
        this.discountPercentage = discountPercentage;
        this.description = description;
        this.validFrom = validFrom;
        this.validTo = validTo;
    }

    public int getDiscountId() { return discountId; }
    public void setDiscountId(int discountId) { this.discountId = discountId; }

    public String getMemberType() { return memberType; }
    public void setMemberType(String memberType) { this.memberType = memberType; }

    public BigDecimal getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(BigDecimal discountPercentage) { this.discountPercentage = discountPercentage; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getValidFrom() { return validFrom; }
    public void setValidFrom(LocalDate validFrom) { this.validFrom = validFrom; }

    public LocalDate getValidTo() { return validTo; }
    public void setValidTo(LocalDate validTo) { this.validTo = validTo; }
}
