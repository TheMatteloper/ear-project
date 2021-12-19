package cvut.reservation.system.service;

import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.dao.PersonDao;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.Personnel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Objects;

@Service
public class PersonnelService {

    private final PersonDao personDao;
    private final ConferenceRoomDao conferenceRoomDao;

    @Autowired
    public PersonnelService(PersonDao personDao, ConferenceRoomDao conferenceRoomDao) {
        this.personDao = personDao;
        this.conferenceRoomDao = conferenceRoomDao;
    }

    @Transactional
    public void addConferenceRoomToPersonnel(ConferenceRoom conferenceRoom, Personnel personnel){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(personnel);

        personnel.addConferenceRoom(conferenceRoom);
        personDao.update(personnel);
    }

    @Transactional
    public void removeConferenceRoomFromPersonnel(ConferenceRoom conferenceRoom, Personnel personnel){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(personnel);

        personnel.removeConferenceRoom(conferenceRoom);
        personDao.update(personnel);
    }
}
