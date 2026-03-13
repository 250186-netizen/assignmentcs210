package airline;

import java.time.LocalDateTime;

public interface FlightSchedule {
    LocalDateTime nextDepartureAfter(LocalDateTime reference);
    String description();
}
