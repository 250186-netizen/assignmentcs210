package airline;

import java.time.LocalDate;

public class Passenger {
    private final String name;
    private final String passportNumber;
    private final LocalDate dateOfBirth;

    public Passenger(String name, String passportNumber, LocalDate dateOfBirth) {
        this.name = name;
        this.passportNumber = passportNumber;
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    @Override
    public String toString() {
        return name + " (Passport: " + passportNumber + ")";
    }
}
