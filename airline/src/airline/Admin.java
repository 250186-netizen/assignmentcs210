package airline;

public class Admin extends Employee {
    public Admin(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
