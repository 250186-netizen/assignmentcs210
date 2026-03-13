package airline;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Flight {
    private final String flightNumber;
    private final Airport departure;
    private final Airport arrival;
    private final int durationInMinutes;
    private final Aircraft aircraft;
    private final List<FlightSchedule> schedules = new ArrayList<>();
    private final List<FlightInstance> flightInstances = new ArrayList<>();

    public Flight(String flightNumber, Airport departure, Airport arrival, int durationInMinutes, Aircraft aircraft) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.durationInMinutes = durationInMinutes;
        this.aircraft = aircraft;
        departure.registerFlight(this);
        arrival.registerFlight(this);
    }

    public void addSchedule(FlightSchedule schedule) {
        schedules.add(schedule);
    }

    public FlightInstance createInstanceFromSchedule(FlightSchedule schedule, String gate, LocalDateTime reference) {
        LocalDateTime departureTime = schedule.nextDepartureAfter(reference);
        if (departureTime == null) {
            throw new IllegalArgumentException("Schedule has no next departure after reference time.");
        }
        FlightInstance instance = new FlightInstance(this, departureTime, gate, aircraft);
        flightInstances.add(instance);
        aircraft.assignFlight(instance);
        return instance;
    }

    public List<FlightInstance> searchInstancesByDate(LocalDate date) {
        List<FlightInstance> matches = new ArrayList<>();
        for (FlightInstance instance : flightInstances) {
            if (instance.getDepartureTime().toLocalDate().equals(date)) {
                matches.add(instance);
            }
        }
        return matches;
    }

    public List<FlightInstance> getInstances() {
        return Collections.unmodifiableList(flightInstances);
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public Airport getDeparture() {
        return departure;
    }

    public Airport getArrival() {
        return arrival;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    @Override
    public String toString() {
        return flightNumber + ": " + departure.getCode() + " -> " + arrival.getCode();
    }
}
