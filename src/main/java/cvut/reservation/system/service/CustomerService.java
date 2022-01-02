package cvut.reservation.system.service;

import cvut.reservation.system.dao.CustomerDao;
import cvut.reservation.system.enums.Role;
import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class CustomerService {

    private final CustomerDao dao;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public CustomerService(CustomerDao dao, PasswordEncoder passwordEncoder) {
        this.dao = dao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void persist(Customer customer) {
        Objects.requireNonNull(customer);
        customer.encodePassword(passwordEncoder);
        if (customer.getRole() == null) {
            customer.setRole(Role.USER);
        }
        createReservation(customer);
        dao.persist(customer);
    }

    public void createReservation(Customer customer){
        if(customer.getRole() == Role.ADMIN){
            return;
        }
        Reservation reservation = new Reservation();
        reservation.setOwner(customer);
        customer.setReservation(reservation);
    }

    @Transactional(readOnly = true)
    public boolean exists(String username) {
        return dao.findByUsername(username) != null;
    }

    public Reservation getCurrentReservation() {
        final Customer customer = (Customer) SecurityUtils.getCurrrentUser();
        assert customer != null;
        return customer.getReservation();
    }



}
