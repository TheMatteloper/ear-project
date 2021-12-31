package cvut.reservation.system.service.security;

import cvut.reservation.system.config.PersistenceConfig;
import cvut.reservation.system.dao.CustomerDao;
import cvut.reservation.system.dao.PersonDao;
import cvut.reservation.system.dao.RoomManagerDao;
import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import cvut.reservation.system.model.RoomManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    private final PersonDao personDao;



    @Autowired
    public UserDetailsService(PersonDao personDao,RoomManagerDao roomManagerDao) {
        this.personDao = personDao;

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        final Person person = personDao.findByUsername(username);

        if (person == null ) {
            throw new UsernameNotFoundException("User with username " + username + " not found.");
        }
        return new cvut.reservation.system.security.model.UserDetails(person);
    }
}
