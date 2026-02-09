package reservation;

import java.time.LocalDate;

public record Reservation(
        Long roomId,
        Long userId,

        LocalDate startDate,
        LocalDate endDate,

        Status status
) {}
