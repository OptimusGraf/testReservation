package reservation;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
// разобраться со статусом, что его нельзя указывать
@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationService reservationService;
    private static final Logger log = LoggerFactory.getLogger(ReservationController.class);

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        log.info("Called getReservationById, id=" +id);
        return ResponseEntity.ok(reservationService.getReservationById(id));
    }

    @GetMapping()
    public ResponseEntity<List<Reservation>> getAllReservation(){ //фильтры можнго добавить

        log.info("Called getAllReservation");
        return ResponseEntity.ok(reservationService.getAllReservation());
    }

    @GetMapping("/byuser/{userId}")
    public ResponseEntity<List<Reservation>> getAllUsersReservation(@PathVariable Long userId){
        log.info("Called getAllUsersReservation userId=" + userId);
        return ResponseEntity.ok(reservationService.getAllUsersReservation(userId));
    }

    @PostMapping()
    public ResponseEntity<Reservation> createReservation(@RequestBody Reservation reservation){
        log.info("Called createReservation ");
        return ResponseEntity.status(HttpStatus.CREATED).
                body(reservationService.createReservation(reservation));
    }

    @PutMapping("/{id}")
    ResponseEntity<Reservation> updateReservation(@PathVariable Long id, @RequestBody Reservation reservation){
        log.info("Called updateReservation id = {}",id);
        return ResponseEntity.ok(reservationService.updateReservation(id,reservation));
    }




}
