package airline;

public final class Enums {
    private Enums() {}

    public enum FlightStatus {
        ACTIVE, SCHEDULED, DELAYED, DEPARTED, LANDED, IN_AIR, ARRIVED, CANCELLED, DIVERTED, UNKNOWN
    }

    public enum PaymentStatus {
        UNPAID, PENDING, COMPLETED, FAILED, DECLINED, CANCELLED, ABANDONED, SETTLING, SETTLED, REFUNDED
    }

    public enum ReservationStatus {
        REQUESTED, PENDING, CONFIRMED, CHECKED_IN, CANCELLED, ABANDONED
    }

    public enum SeatClass {
        ECONOMY, ECONOMY_PLUS, PREFERRED_ECONOMY, BUSINESS, FIRST_CLASS
    }

    public enum SeatType {
        REGULAR, ACCESSIBLE, EMERGENCY_EXIT, EXTRA_LEG_ROOM
    }

    public enum AccountStatus {
        ACTIVE, CLOSED, CANCELED, BLACKLISTED, BLOCKED
    }
}
