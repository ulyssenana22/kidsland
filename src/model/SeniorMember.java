package model;

import java.time.LocalDate;

public class SeniorMember extends MemberCustomer {
    public SeniorMember(int customerId, int memberId, String name, String email, String phone,
                        String passwordHash, LocalDate joinDate) {
        super(customerId, memberId, name, email, phone, passwordHash, "senior", joinDate);
    }

    @Override
    public double getDiscount() {
        return 20.0;
    }
}
