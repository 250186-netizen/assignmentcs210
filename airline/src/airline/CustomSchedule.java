package airline;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class CustomSchedule implements FlightSchedule {
    private final LocalDate customDate;
    private final LocalTime departureTime;

    public CustomSchedule(LocalDate customDate, LocalTime departureTime) {
        this.customDate = customDate;
        this.departureTime = departureTime;
    }

    @Override
    public LocalDateTime nextDepartureAfter(LocalDateTime reference) {
        LocalDateTime candidate = LocalDateTime.of(customDate, departureTime);
        return candidate.isAfter(reference) ? candidate : null;
    }

    @Override
    public String description() {
        return "Custom on " + customDate + " at " + departureTime;
    }
}
