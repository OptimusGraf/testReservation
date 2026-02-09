package reservation;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationsRepository reservationsRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(
            ReservationsRepository reservationsRepository,
            ReservationMapper reservationMapper
    ) {
        this.reservationsRepository = reservationsRepository;
        this.reservationMapper = reservationMapper;

    }


    public Reservation getReservationById(Long id) {
        ReservationEntity reservationEntity =
                reservationsRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("not found"));

        return reservationMapper.toDomain(reservationEntity);
    }

    public List<Reservation> getAllReservation() { //по идее можно добавить фильтры и или с какой страницы
        return reservationsRepository.findAll().
                stream().map(reservationMapper::toDomain).toList();
    }

    public List<Reservation> getAllUsersReservation(Long userId) {
        return reservationsRepository.findByUserId(userId).
                stream().map(reservationMapper::toDomain).toList();
    }

    public Reservation createReservation(Reservation reservation) {
        ReservationEntity reservationEntity = reservationMapper.toEntity(reservation);
        ReservationEntity savedEntity = reservationsRepository.save(reservationEntity);
        return reservationMapper.toDomain(savedEntity);
    }

    public Reservation updateReservation(Long id, Reservation updatedReservation) {
        ReservationEntity entityToSave = reservationsRepository.findById(id).orElseThrow();// добавить иск
        entityToSave.setRoomId(updatedReservation.roomId());
        entityToSave.setStartDate(updatedReservation.startDate());
        entityToSave.setEndDate(updatedReservation.endDate());
        var savedEntity = reservationsRepository.save(entityToSave);
        return reservationMapper.toDomain(savedEntity);

    }



}

