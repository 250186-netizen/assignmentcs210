package airline;

public class FrontDeskOfficer extends Employee {
    public FrontDeskOfficer(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    @Override
    public String getRole() {
        return "FrontDeskOfficer";
    }
}
