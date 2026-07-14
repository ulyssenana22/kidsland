package service;

public class AuthResult {
    private final boolean success;
    private final String role;
    private final Object user;
    private final String message;

    public AuthResult(boolean success, String role, Object user, String message) {
        this.success = success;
        this.role = role;
        this.user = user;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public String getRole() { return role; }
    public Object getUser() { return user; }
    public String getMessage() { return message; }
}
