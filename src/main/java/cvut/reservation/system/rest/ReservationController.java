package cvut.reservation.system.rest;


import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.model.ReservationItem;
import cvut.reservation.system.rest.util.RestUtils;
import cvut.reservation.system.security.model.AuthenticationToken;
import cvut.reservation.system.service.CustomerService;
import cvut.reservation.system.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;



@RestController
@RequestMapping("/rest/reservation")
@PreAuthorize("hasAnyRole('ROLE_USER')")
public class ReservationController {

    private final ReservationService reservationService;
    private final CustomerService customerService;


    @Autowired
    public ReservationController(ReservationService reservationService, CustomerService customerService) {
        this.reservationService = reservationService;
        this.customerService = customerService;
    }

    @PutMapping(value = "/timeslots/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addItem(@PathVariable Integer id,@RequestBody ReservationItem item) {
        final Reservation reservation = customerService.getCurrentReservation();
        reservationService.addItem(reservation, item, id);
    }

    @DeleteMapping(value = "/timeslots/del", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void removeItem(@RequestBody ReservationItem item) {
        final Reservation reservation = customerService.getCurrentReservation();
        reservationService.removeItem(reservation, item);
    }

    @DeleteMapping(value = "/del")
    public void removeItems() {
        final Reservation reservation = customerService.getCurrentReservation();
        reservationService.removeItems(reservation);
    }

    @GetMapping(value = "/current",produces = MediaType.APPLICATION_JSON_VALUE)
    public Reservation getCurrentReservation(Principal principal) {
        final AuthenticationToken auth = (AuthenticationToken) principal;
        Customer customer = (Customer) auth.getPrincipal().getUser();
        return customer.getReservation();
    }
}
