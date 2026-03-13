package airline;

import airline.Enums.SeatClass;
import airline.Enums.SeatType;

public class Seat {
    protected final String seatNumber;
    protected final SeatType type;
    protected final SeatClass seatClass;

    public Seat(String seatNumber, SeatType type, SeatClass seatClass) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.seatClass = seatClass;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public SeatClass getSeatClass() {
        return seatClass;
    }
}
