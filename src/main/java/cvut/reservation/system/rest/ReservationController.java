package cvut.reservation.system.rest;

import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.model.ReservationItem;
import cvut.reservation.system.service.CustomerService;
import cvut.reservation.system.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/reservation")
@PreAuthorize("hasAnyRole('POZICE_ADMIN', 'POZICE_USER', 'POZICE_RECEPNI')")
public class ReservationController {

    private final ReservationService reservationService;

    private final CustomerService userService;

    @Autowired
    public ReservationController(ReservationService reservationService, CustomerService userService) {
        this.reservationService = reservationService;
        this.userService = userService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public Reservation getReservation() {
        return userService.getCurrentReservation();
    }

    @PutMapping(value = "/timeslots", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addItem(@RequestBody ReservationItem item) {
        final Reservation reservation = getReservation();
        reservationService.addItem(reservation, item);
    }

    @DeleteMapping(value = "timeslots", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void removeItem(@RequestBody ReservationItem item) {
        final Reservation reservation = getReservation();
        reservationService.removeItem(reservation, item);
    }
}
