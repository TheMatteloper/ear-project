package cvut.reservation.system.rest;

import cvut.reservation.system.enums.Role;
import cvut.reservation.system.exception.EarException;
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
import java.util.Objects;

@RestController
@RequestMapping("/rest/orders")
public class OrderController {

    private final OrderService orderService;

    private final CustomerService customerService;

    @Autowired
    public OrderController(OrderService orderService, CustomerService customerService) {
        this.orderService = orderService;
        this.customerService = customerService;
    }

    @PreAuthorize("hasAnyRole('ROLE_USER')")
    @PostMapping()
    public ResponseEntity<Void> createOrder(Principal principal) {
        final Authentication auth = (Authentication) principal;
        final Reservation forOrder;
        if (auth != null && auth.isAuthenticated()) {
            forOrder = customerService.getCurrentReservation();
        } else {
            throw new EarException("no data");
        }
        final Order order = orderService.create(forOrder);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", order.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER','ROLE_ROOM_MANAGER')")
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Order getOrder(Principal principal, @PathVariable Integer id) {
        final Order order = orderService.find(id);
        if (order == null) {
            throw NotFoundException.create("Order", id);
        }
        final AuthenticationToken auth = (AuthenticationToken) principal;
        if (auth.getPrincipal().getUser().getRole() != Role.ADMIN && !order.getCustomer().getId().equals(auth.getPrincipal().getUser().getId())) {
            throw new AccessDeniedException("Cannot acces order or another customer");
        }
        return order;
    }


}
