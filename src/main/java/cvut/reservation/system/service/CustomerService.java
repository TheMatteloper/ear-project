package cvut.reservation.system.service;

import cvut.reservation.system.dao.CustomerDao;
import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.security.SecurityUtils;
import org.apache.catalina.security.SecurityUtil;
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

    public void persist(Customer customer) {
        Objects.requireNonNull(customer);
        customer.encodePassword(passwordEncoder);
        dao.persist(customer);
    }


    /*@Transactional(readOnly = true)
    public boolean exists(String username) {
        return dao.findByUsername(username) != null;
    }*/ //potreba zrprovoznit v modelu

    /*
    public Reservation getCurrentReservation() {
        final Customer currentUser = SecurityUtils.getCurrrentUser();
        assert currentUser != null;
        if (currentUser.isAdmin()) {
            //chyba admin nemuze nakupovat
        }
        return currentUser.getReservation();
    }

     */

    /*
    public Customer getCurrentCustomer() {
        final Customer currentCustomer = SecurityUtils.getCurrentUser();
        assert currentCustomer != null;
        if (currentCustomer.isAdmin()) {
            throw new CartAccessException("Admin cannot shop, so it does not have a cart either.");
        }
        return currentUser.getCart();
    }

     */
}
