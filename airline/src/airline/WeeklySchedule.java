package airline;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;

public class WeeklySchedule implements FlightSchedule {
    private final DayOfWeek dayOfWeek;
    private final LocalTime departureTime;

    public WeeklySchedule(DayOfWeek dayOfWeek, LocalTime departureTime) {
        this.dayOfWeek = dayOfWeek;
        this.departureTime = departureTime;
    }

    @Override
    public LocalDateTime nextDepartureAfter(LocalDateTime reference) {
        LocalDate candidateDate = reference.toLocalDate().with(TemporalAdjusters.nextOrSame(dayOfWeek));
        LocalDateTime candidate = LocalDateTime.of(candidateDate, departureTime);
        if (!candidate.isAfter(reference)) {
            candidate = candidate.plusWeeks(1);
        }
        return candidate;
    }

    @Override
    public String description() {
        return "Weekly on " + dayOfWeek + " at " + departureTime;
    }
}
