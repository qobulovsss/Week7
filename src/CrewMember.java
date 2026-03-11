public class CrewMember extends Person {
    private String role;
    private String employeeId;
    public CrewMember(String name, Address address, String email, String phone, Account account, String role, String employeeId) {
        super(name, address, email, phone, account);
        this.role = role;
        this.employeeId = employeeId;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    public String getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}
