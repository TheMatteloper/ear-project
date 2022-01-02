package cvut.reservation.system.service;

import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.dao.RoomManagerDao;
import cvut.reservation.system.enums.Role;
import cvut.reservation.system.exception.NotFoundException;
import cvut.reservation.system.model.*;
import cvut.reservation.system.security.SecurityUtils;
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
    public void addConferenceRoomToPersonnel(Integer id){
        ConferenceRoom conferenceRoom = conferenceRoomDao.find(id);
        if(conferenceRoom == null){
            throw new NotFoundException("conference room not exist");
        }
        RoomManager roomManager = getCurrentUser();
        roomManager.addConferenceRoom(conferenceRoom);
        roomManagerDao.update(roomManager);
    }

    @Transactional
    public void removeConferenceRoomFromPersonnel(Integer id){
        ConferenceRoom conferenceRoom = conferenceRoomDao.find(id);
        if(conferenceRoom == null){
            throw new NotFoundException("conference room not exist");
        }
        RoomManager roomManager = getCurrentUser();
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
        if (roomManager.getRole() == null) {
            roomManager.setRole(Role.ROOM_MANGER);
        }
        roomManagerDao.persist(roomManager);
    }

    public RoomManager getCurrentUser() {
        final RoomManager roomManager = (RoomManager) SecurityUtils.getCurrrentUser();
        assert roomManager != null;
        return roomManager;
    }

}
