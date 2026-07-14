package model;

import java.time.LocalDate;

public abstract class MemberCustomer extends Customer {
    protected int memberId;
    protected String passwordHash;
    protected String memberType;
    protected LocalDate joinDate;

    public MemberCustomer() {}

    public MemberCustomer(int customerId, int memberId, String name, String email, String phone,
                          String passwordHash, String memberType, LocalDate joinDate) {
        super(customerId, name, email, phone, "member");
        this.memberId = memberId;
        this.passwordHash = passwordHash;
        this.memberType = memberType;
        this.joinDate = joinDate;
    }

    public abstract double getDiscount();

    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getMemberType() { return memberType; }
    public void setMemberType(String memberType) { this.memberType = memberType; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
}
