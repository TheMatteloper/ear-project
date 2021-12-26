package cvut.reservation.system.rest;

<<<<<<< HEAD

import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.rest.util.RestUtils;
import cvut.reservation.system.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/rest/reservation")
=======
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
>>>>>>> origin/Semestral_Project
public class ReservationController {

    private final ReservationService reservationService;

<<<<<<< HEAD
    @Autowired
    ReservationController(ReservationService reservationService){
        this.reservationService = reservationService;
    }


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createReservation(Principal principal, @RequestBody Reservation reservation){
        final Authentication auth = (Authentication) principal;
        reservationService.persist(reservation);

        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}",reservation.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
=======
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
>>>>>>> origin/Semestral_Project
    }
}
