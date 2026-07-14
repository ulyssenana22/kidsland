package model;

import java.time.LocalDate;

public class ChildMember extends MemberCustomer {
    public ChildMember(int customerId, int memberId, String name, String email, String phone,
                       String passwordHash, LocalDate joinDate) {
        super(customerId, memberId, name, email, phone, passwordHash, "child", joinDate);
    }

    @Override
    public double getDiscount() {
        return 30.0;
    }
}
