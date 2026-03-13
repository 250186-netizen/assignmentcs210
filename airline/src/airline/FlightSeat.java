package airline;

import airline.Enums.SeatClass;
import airline.Enums.SeatType;

public class FlightSeat extends Seat {
    private final double fare;
    private boolean reserved;

    public FlightSeat(String seatNumber, SeatType type, SeatClass seatClass, double fare) {
        super(seatNumber, type, seatClass);
        this.fare = fare;
        this.reserved = false;
    }

    public double getFare() {
        return fare;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    @Override
    public String toString() {
        return seatNumber + " [" + seatClass + ", $" + fare + "]";
    }
}
