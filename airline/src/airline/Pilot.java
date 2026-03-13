package airline;

public class Pilot extends Employee {
    public Pilot(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    @Override
    public String getRole() {
        return "Pilot";
    }
}
