package airline;

import airline.Enums.SeatClass;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class Airline {
    private final String name;
    private final String code;
    private final List<Aircraft> aircrafts = new ArrayList<>();
    private final List<Flight> flights = new ArrayList<>();

    public Airline(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public void addAircraft(Aircraft aircraft) {
        aircrafts.add(aircraft);
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public List<FlightInstance> searchFlights(String sourceCode, String destinationCode, java.time.LocalDate date) {
        return flights.stream()
                .filter(f -> f.getDeparture().getCode().equalsIgnoreCase(sourceCode)
                        && f.getArrival().getCode().equalsIgnoreCase(destinationCode))
                .flatMap(f -> f.searchInstancesByDate(date).stream())
                .collect(Collectors.toList());
    }

    public FlightReservation createReservation(FlightInstance instance, List<Passenger> passengers, SeatClass seatClass) {
        FlightReservation reservation = new FlightReservation(UUID.randomUUID().toString().substring(0, 8), instance);
        for (Passenger passenger : passengers) {
            FlightSeat seat = instance.reserveSeat(seatClass);
            if (seat == null) {
                throw new IllegalStateException("Not enough seats available in " + seatClass);
            }
            reservation.addPassenger(passenger, seat);
        }
        return reservation;
    }

    public void notifyCustomer(Notification notification) {
        notification.send();
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}
