package cvut.reservation.system.service;

import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.dao.PersonDao;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.RoomManager;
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
}
