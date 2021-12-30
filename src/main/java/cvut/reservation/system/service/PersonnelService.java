package cvut.reservation.system.service;

import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.dao.PersonDao;
import cvut.reservation.system.enums.Position;
import cvut.reservation.system.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Objects;

@Service
public class PersonnelService {

    private final PersonDao personDao;
    private final ConferenceRoomDao conferenceRoomDao;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public PersonnelService(PersonDao personDao, ConferenceRoomDao conferenceRoomDao, PasswordEncoder passwordEncoder) {
        this.personDao = personDao;
        this.conferenceRoomDao = conferenceRoomDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void addConferenceRoomToPersonnel(ConferenceRoom conferenceRoom, RoomManager roomManager){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(roomManager);

        roomManager.addConferenceRoom(conferenceRoom);
        personDao.update(roomManager);
    }

    @Transactional
    public void removeConferenceRoomFromPersonnel(ConferenceRoom conferenceRoom, RoomManager roomManager){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(roomManager);

        roomManager.removeConferenceRoom(conferenceRoom);
        personDao.update(roomManager);
    }
    //readOnly = true
    @Transactional()
    public boolean exists(String username) {
        return personDao.findByUsername(username) != null;
    }

    @Transactional
    public void persist(Person person){
        Objects.requireNonNull(person);
        person.encodePassword(passwordEncoder);
        if (person.getPosition() == null) {
            person.setPosition(Position.USER);
        }
        personDao.persist(person);
    }

}
