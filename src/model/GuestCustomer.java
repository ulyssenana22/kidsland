package model;

public class GuestCustomer extends Customer {
    public GuestCustomer() {}

    public GuestCustomer(int customerId, String name, String email, String phone) {
        super(customerId, name, email, phone, "guest");
    }

    public double getDiscount() {
        return 0.0;
    }
}
