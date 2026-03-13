package airline;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer extends Person {
    private final String frequentFlyerNumber;
    private final List<Itinerary> itineraries = new ArrayList<>();

    public Customer(String name, Address address, String email, String phone, Account account, String frequentFlyerNumber) {
        super(name, address, email, phone, account);
        this.frequentFlyerNumber = frequentFlyerNumber;
    }

    public void addItinerary(Itinerary itinerary) {
        itineraries.add(itinerary);
    }

    public List<Itinerary> getItineraries() {
        return Collections.unmodifiableList(itineraries);
    }

    public String getFrequentFlyerNumber() {
        return frequentFlyerNumber;
    }

    @Override
    public String getRole() {
        return "Customer";
    }
}
