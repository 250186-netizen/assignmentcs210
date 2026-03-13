package airline;

import airline.Enums.ReservationStatus;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FlightReservation {
    private final String reservationNumber;
    private final FlightInstance flight;
    private final Map<Passenger, FlightSeat> seatMap = new LinkedHashMap<>();
    private final LocalDateTime creationDate;
    private ReservationStatus status;
    private Payment payment;

    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight = flight;
        this.creationDate = LocalDateTime.now();
        this.status = ReservationStatus.REQUESTED;
    }

    public void addPassenger(Passenger passenger, FlightSeat seat) {
        seatMap.put(passenger, seat);
    }

    public List<Passenger> getPassengers() {
        return List.copyOf(seatMap.keySet());
    }

    public Map<Passenger, FlightSeat> getSeatMap() {
        return Collections.unmodifiableMap(seatMap);
    }

    public double totalFare() {
        return seatMap.values().stream().mapToDouble(FlightSeat::getFare).sum();
    }

    public boolean confirm(Payment payment) {
        this.payment = payment;
        boolean ok = payment.makeTransaction();
        status = ok ? ReservationStatus.CONFIRMED : ReservationStatus.PENDING;
        return ok;
    }

    public boolean cancel(boolean eligibleForRefund) {
        if (status == ReservationStatus.CANCELLED) {
            return false;
        }
        for (FlightSeat seat : seatMap.values()) {
            flight.releaseSeat(seat.getSeatNumber());
        }
        if (eligibleForRefund && payment != null) {
            payment.refund();
        }
        status = ReservationStatus.CANCELLED;
        return true;
    }

    public FlightInstance getFlight() {
        return flight;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public String getReservationNumber() {
        return reservationNumber;
    }

    public Payment getPayment() {
        return payment;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "number='" + reservationNumber + '\'' +
                ", flight=" + flight.getFlight().getFlightNumber() +
                ", passengers=" + seatMap.size() +
                ", totalFare=$" + totalFare() +
                ", status=" + status +
                '}';
    }
}
