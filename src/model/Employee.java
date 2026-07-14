package model;

import java.time.LocalDate;

public class Employee extends Person {
    private int employeeId;
    private String passwordHash;
    private String role;
    private LocalDate hireDate;

    public Employee() {}

    public Employee(int employeeId, String name, String email, String phone,
                    String passwordHash, String role, LocalDate hireDate) {
        super(employeeId, name, email, phone);
        this.employeeId = employeeId;
        this.passwordHash = passwordHash;
        this.role = role;
        this.hireDate = hireDate;
    }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
}
