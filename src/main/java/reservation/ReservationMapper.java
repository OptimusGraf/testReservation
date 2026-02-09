package reservation;

import org.springframework.stereotype.Component;

@Component
public  class ReservationMapper {

    public  Reservation toDomain(ReservationEntity entity) {
        return new Reservation(entity.getRoomId(), entity.getUserId(),
                entity.getStartDate(), entity.getEndDate(), entity.getStatus());
    }

    public  ReservationEntity toEntity(Reservation reservation) {
        return new ReservationEntity(
                reservation.roomId(),
                reservation.userId(),
                reservation.startDate(),
                reservation.endDate(),
                reservation.status()
        );
    }
}
