package airline;

public abstract class Person {
    protected final String name;
    protected final Address address;
    protected final String email;
    protected final String phone;
    protected final Account account;

    protected Person(String name, Address address, String email, String phone, Account account) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public abstract String getRole();
}
