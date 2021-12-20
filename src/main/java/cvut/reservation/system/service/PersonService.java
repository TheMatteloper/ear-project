package cvut.reservation.system.service;

import cvut.reservation.system.dao.PersonDao;
import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import java.util.Objects;

import cvut.reservation.system.model.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import cvut.reservation.system.util.Constants;

@Component
public class PersonService {

    private final PersonDao dao;

    final Person currentUser = new Customer(); // singleton simulating logged-in user

    @Autowired
    public PersonService(PersonDao dao) {
        this.dao = dao;
    }
    /*
    @Transactional
    public void persist(Person user) {
        Objects.requireNonNull(user);
        if (Customer.getPosition() == null) {
            user.setPosition(Constants.DEFAULT_POSITION);
        }
        createReservation(user);
        dao.persist(user);
    }

    */
     /*
    private void createReservation(Customer user) {
        user.setReservation(new Reservation());
    }
    */
    @Transactional(readOnly = true)
    public boolean exists(String username) {
        /*
        return dao.findByUsername(username) != null;
        */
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