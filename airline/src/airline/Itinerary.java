package airline;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Itinerary {
    private final String customerId;
    private final Airport startingAirport;
    private final Airport finalAirport;
    private final LocalDateTime creationDate;
    private final List<FlightReservation> reservations = new ArrayList<>();

    public Itinerary(String customerId, Airport startingAirport, Airport finalAirport) {
        this.customerId = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport = finalAirport;
        this.creationDate = LocalDateTime.now();
    }

    public void addReservation(FlightReservation reservation) {
        reservations.add(reservation);
    }

    public List<FlightReservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public boolean makeReservation() {
        return !reservations.isEmpty();
    }

    public boolean makePayment() {
        return reservations.stream().allMatch(r -> r.getPayment() != null);
    }

    public double totalCost() {
        return reservations.stream().mapToDouble(FlightReservation::totalFare).sum();
    }

    @Override
    public String toString() {
        return "Itinerary{" +
                "customerId='" + customerId + '\'' +
                ", route=" + startingAirport.getCode() + " -> " + finalAirport.getCode() +
                ", reservations=" + reservations.size() +
                ", totalCost=$" + totalCost() +
                '}';
    }
}
