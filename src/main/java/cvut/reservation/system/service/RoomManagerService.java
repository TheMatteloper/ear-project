package cvut.reservation.system.service;

import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.dao.RoomManagerDao;
import cvut.reservation.system.enums.Position;
import cvut.reservation.system.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Objects;

@Service
public class RoomManagerService {

    private final RoomManagerDao roomManagerDao;
    private final ConferenceRoomDao conferenceRoomDao;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public RoomManagerService(RoomManagerDao roomManagerDao, ConferenceRoomDao conferenceRoomDao, PasswordEncoder passwordEncoder) {
        this.roomManagerDao = roomManagerDao;
        this.conferenceRoomDao = conferenceRoomDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void addConferenceRoomToPersonnel(ConferenceRoom conferenceRoom, RoomManager roomManager){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(roomManager);

        roomManager.addConferenceRoom(conferenceRoom);
        roomManagerDao.update(roomManager);
    }

    @Transactional
    public void removeConferenceRoomFromPersonnel(ConferenceRoom conferenceRoom, RoomManager roomManager){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(roomManager);

        roomManager.removeConferenceRoom(conferenceRoom);
        roomManagerDao.update(roomManager);
    }
    //readOnly = true
    @Transactional()
    public boolean exists(String username) {
        return roomManagerDao.findByUsername(username) != null;
    }

    @Transactional
    public void persist(RoomManager roomManager){
        Objects.requireNonNull(roomManager);
        roomManager.encodePassword(passwordEncoder);
        if (roomManager.getPosition() == null) {
            roomManager.setPosition(Position.ADMIN);
        }
        roomManagerDao.persist(roomManager);
    }

}
