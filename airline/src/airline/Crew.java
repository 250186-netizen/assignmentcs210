package airline;

public class Crew extends Employee {
    public Crew(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    @Override
    public String getRole() {
        return "Crew";
    }
}
