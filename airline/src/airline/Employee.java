package airline;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Employee extends Person {
    private final List<FlightInstance> assignedFlights = new ArrayList<>();

    protected Employee(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    public void assignFlight(FlightInstance instance) {
        assignedFlights.add(instance);
    }

    public List<FlightInstance> getAssignedFlights() {
        return Collections.unmodifiableList(assignedFlights);
    }
}
