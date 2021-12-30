package cvut.reservation.system.rest;

import cvut.reservation.system.enums.Position;
import cvut.reservation.system.exception.NotFoundException;
import cvut.reservation.system.model.Order;
import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.rest.util.RestUtils;
import cvut.reservation.system.security.model.AuthenticationToken;
import cvut.reservation.system.service.CustomerService;
import cvut.reservation.system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/rest/orders")
@PreAuthorize("permitAll()")
public class OrderController {

    private final OrderService orderService;

    private final CustomerService customerService;

    @Autowired
    public OrderController(OrderService orderService, CustomerService customerService) {
        this.orderService = orderService;
        this.customerService = customerService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createOrder(Principal principal, @RequestBody(required = false)Reservation reservation) {
        final Authentication auth = (Authentication) principal;
        final Reservation forOrder;
        if (auth != null && auth.isAuthenticated()) {
            forOrder = customerService.getCurrentReservation();
        } else {
            forOrder = reservation;
        }
        final Order order = orderService.create(forOrder);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", order.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('POZICE_ADMIN', 'POZICE_USER', 'POZICE_SPRAVCE')")
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Order getOrder(Principal principal, @PathVariable Integer id) {
        final Order order = orderService.find(id);
        if (order == null) {
            throw NotFoundException.create("Order", id);
        }
        final AuthenticationToken auth = (AuthenticationToken) principal;
        if (auth.getPrincipal().getUser().getPosition() != Position.ADMIN && !order.getCustomer().getId().equals(auth.getPrincipal().getUser().getId())) {
            throw new AccessDeniedException("Cannot acces order or another customer");
        }
        return order;
    }
}
