package service;

import model.Customer;
import model.Employee;

public class UserSession {
    private Customer customer;
    private Employee employee;

    public Customer getCustomer() { return customer; }
    public Employee getEmployee() { return employee; }

    public boolean isGuest() {
        return customer == null && employee == null;
    }

    public boolean isEmployee() {
        return employee != null;
    }

    public void loginCustomer(Customer customer) {
        this.customer = customer;
        this.employee = null;
    }

    public void loginEmployee(Employee employee) {
        this.employee = employee;
        this.customer = null;
    }

    public void logout() {
        this.customer = null;
        this.employee = null;
    }

    public String getDisplayName() {
        if (customer != null) return customer.getName();
        if (employee != null) return employee.getName();
        return "Guest";
    }

    public double getDiscountPercentage() {
        if (customer instanceof model.MemberCustomer member) {
            return member.getDiscount();
        }
        return 0.0;
    }
}
