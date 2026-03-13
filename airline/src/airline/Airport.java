package airline;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Airport {
    private final String name;
    private final Address address;
    private final String code;
    private final List<Flight> flights = new ArrayList<>();

    public Airport(String name, Address address, String code) {
        this.name = name;
        this.address = address;
        this.code = code;
    }

    public void registerFlight(Flight flight) {
        flights.add(flight);
    }

    public List<Flight> getFlights() {
        return Collections.unmodifiableList(flights);
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}
