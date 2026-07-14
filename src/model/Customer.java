package model;

public abstract class Customer extends Person {
    protected int customerId;
    protected String customerType;

    public Customer() {}

    public Customer(int customerId, String name, String email, String phone, String customerType) {
        super(customerId, name, email, phone);
        this.customerId = customerId;
        this.customerType = customerType;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustomerType() { return customerType; }
    public void setCustomerType(String customerType) { this.customerType = customerType; }
}
