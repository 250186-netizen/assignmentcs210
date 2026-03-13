package airline;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aircraft {
    private final String name;
    private final String model;
    private final int manufacturingYear;
    private final List<FlightSeat> seats;
    private final List<FlightInstance> flights = new ArrayList<>();

    public Aircraft(String name, String model, int manufacturingYear, List<FlightSeat> seats) {
        this.name = name;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
        this.seats = new ArrayList<>(seats);
    }

    public List<FlightInstance> getFlights() {
        return Collections.unmodifiableList(flights);
    }

    public void assignFlight(FlightInstance instance) {
        flights.add(instance);
    }

    public List<FlightSeat> createSeatLayoutCopy() {
        List<FlightSeat> copy = new ArrayList<>();
        for (FlightSeat seat : seats) {
            copy.add(new FlightSeat(seat.getSeatNumber(), seat.type, seat.seatClass, seat.getFare()));
        }
        return copy;
    }

    @Override
    public String toString() {
        return name + " " + model + " (" + manufacturingYear + ")";
    }
}
