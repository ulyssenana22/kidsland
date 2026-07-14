package model;

import java.time.LocalDate;

public class RegularMember extends MemberCustomer {
    public RegularMember(int customerId, int memberId, String name, String email, String phone,
                         String passwordHash, LocalDate joinDate) {
        super(customerId, memberId, name, email, phone, passwordHash, "regular", joinDate);
    }

    @Override
    public double getDiscount() {
        return 10.0;
    }
}
