package airline;

import airline.Enums.FlightStatus;
import airline.Enums.SeatClass;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FlightInstance {
    private final Flight flight;
    private final LocalDateTime departureTime;
    private final LocalDateTime arrivalTime;
    private final String gate;
    private FlightStatus status;
    private final Aircraft aircraft;
    private final List<FlightSeat> seats;
    private final List<Employee> assignedCrew = new ArrayList<>();

    public FlightInstance(Flight flight, LocalDateTime departureTime, String gate, Aircraft aircraft) {
        this.flight = flight;
        this.departureTime = departureTime;
        this.arrivalTime = departureTime.plusMinutes(flight.getDurationInMinutes());
        this.gate = gate;
        this.status = FlightStatus.SCHEDULED;
        this.aircraft = aircraft;
        this.seats = aircraft.createSeatLayoutCopy();
    }

    public boolean cancel() {
        if (status == FlightStatus.CANCELLED) {
            return false;
        }
        status = FlightStatus.CANCELLED;
        return true;
    }

    public void updateStatus(FlightStatus status) {
        this.status = status;
    }

    public void assignEmployee(Employee employee) {
        assignedCrew.add(employee);
        employee.assignFlight(this);
    }

    public FlightSeat reserveSeat(SeatClass seatClass) {
        for (FlightSeat seat : seats) {
            if (!seat.isReserved() && seat.getSeatClass() == seatClass) {
                seat.setReserved(true);
                return seat;
            }
        }
        return null;
    }

    public void releaseSeat(String seatNumber) {
        for (FlightSeat seat : seats) {
            if (seat.getSeatNumber().equals(seatNumber)) {
                seat.setReserved(false);
                return;
            }
        }
    }

    public long getAvailableSeatCount() {
        return seats.stream().filter(s -> !s.isReserved()).count();
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public Flight getFlight() {
        return flight;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public List<Employee> getAssignedCrew() {
        return Collections.unmodifiableList(assignedCrew);
    }

    @Override
    public String toString() {
        return flight + " | departs=" + departureTime + " | arrives=" + arrivalTime +
                " | gate=" + gate + " | status=" + status + " | availableSeats=" + getAvailableSeatCount();
    }
}
