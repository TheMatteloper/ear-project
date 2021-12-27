package cvut.reservation.system.service;

import cvut.reservation.system.dao.OrderDao;
import cvut.reservation.system.dao.ReservationDao;
import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Order;
import cvut.reservation.system.model.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@Service
public class OrderService {

    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFHIJKLMNOPQRSTUVWXYZ";
    private static final Random RANDOM = new Random();

    private final OrderDao dao;

    private final ReservationDao reservationDao;

    private final CustomerService userService;

    @Autowired
    public OrderService(OrderDao dao, ReservationDao reservationDao, CustomerService userService) {
        this.dao = dao;
        this.reservationDao = reservationDao;
        this.userService = userService;
    }

    /**
     * Creates new order from the specified reservation
     *
     * @param reservation Reservation from which order is created
     * @return new order
     */
    @Transactional
    public Order create(Reservation reservation) {
        Objects.requireNonNull(reservation);
        final Order order = new Order(reservation);
        if (reservation.getOwner() == null) {
            System.err.println("In order to place a reservation you need to be logged"); //TODO
        }
        order.setCreated(LocalDateTime.now());
        dao.persist(order);
        clearReservation(reservation);
        return order;
    }

    private Customer generateCustomerAccount() {
        final Customer customer = new Customer();
        customer.setFirstName("Customer");
        customer.setLastName("No" + System.currentTimeMillis());
        customer.setUsername("customer-" + System.currentTimeMillis() + "@kbss.felk.cvut.cz");
        final StringBuilder sb = new StringBuilder(5);
        for (int i = 0; i < 5; i++) {
            sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        customer.setPassword(sb.toString());
        userService.persist(customer);
        return customer;
    } //asi zbytecne?

    private void clearReservation(Reservation reservation) {
        reservation.getReservationItems().clear();
        reservationDao.update(reservation);
    }

    @Transactional(readOnly = true)
    public Order find(Integer id) {
        return dao.find(id);
    }

}
