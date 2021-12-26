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

@Service
public class CustomerService {

    private final CustomerDao dao;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public CustomerService(CustomerDao dao, PasswordEncoder passwordEncoder) {
        this.dao = dao;
        this.passwordEncoder = passwordEncoder;
    }

    public void persist(Customer user) {
        /*
        //Admin cannot shop under his administrator account
        if (!user.isAdmin()) {
            user.setReservation(new Reservation());
        }
         */
        dao.persist(user);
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

}
