package service;

import dao.EmployeeDAO;
import dao.MemberDAO;
import model.Employee;
import model.MemberCustomer;
import util.PasswordUtils;

public class AuthService {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    private final MemberDAO memberDAO = new MemberDAO();

    public AuthResult login(String email, String password) {
        String passwordHash = PasswordUtils.hashPassword(password);

        Employee employee = employeeDAO.findByEmailAndPassword(email, passwordHash);
        if (employee != null) {
            return new AuthResult(true, "employee", employee, "Employee login successful");
        }

        MemberCustomer member = memberDAO.findByEmailAndPassword(email, passwordHash);
        if (member != null) {
            return new AuthResult(true, "member", member, "Member login successful");
        }

        return new AuthResult(false, "unknown", null, "Invalid email or password");
    }
}
