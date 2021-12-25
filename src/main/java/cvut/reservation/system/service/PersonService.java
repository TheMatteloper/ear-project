package cvut.reservation.system.service;

import cvut.reservation.system.dao.PersonDao;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import cvut.reservation.system.model.Reservation;
import cvut.reservation.system.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Component
public class PersonService {

    private final PersonDao dao;

    //private final PasswordEncoder passwordEncoder;

    final Person currentUser = new Customer(); // singleton simulating logged-in user

    @Autowired
    public PersonService(PersonDao dao) {
        this.dao = dao;
    }

    /*@Transactional
    public void persist(Person user) {
        Objects.requireNonNull(user);
        //if (Customer.getPosition() == null) {
        //    user.setPosition(Constants.DEFAULT_POSITION);
        //}
        createReservation(user);
        dao.persist(user);
    }*/

    /*private void createReservation(Customer user) {
        //Admin cannot shop under their administrator account
        if (!user.isAdmin()) {
            user.setReservation(new Reservation());
        }
    }*/

    @Transactional(readOnly = true)
    public boolean exists(String username) {
        //return dao.findByUsername(username) != null;
        return true;
    }

    /**
     * Gets the currently logged-in user's reservation.
     *
     * @return Current user's reservation
     */
    /*
    public Reservation getCurrentUserReservation() {
        return currentUser.getReservation();
    }
    */
}