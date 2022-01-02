package cvut.reservation.system.service;

import cvut.reservation.system.dao.BuildingDao;
import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.enums.State;
import cvut.reservation.system.exception.NotFoundException;
import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;

@Service
public class ConferenceRoomService {

    private final ConferenceRoomDao conferenceRoomDao;
    private final BuildingDao buildingDao;

    @Autowired
    public ConferenceRoomService(ConferenceRoomDao conferenceRoomDao, BuildingDao buildingDao) {
        this.conferenceRoomDao = conferenceRoomDao;
        this.buildingDao = buildingDao;
    }

    //to do
    @Transactional
    public void createConferenceRoom(ConferenceRoom conferenceRoom){
        Objects.requireNonNull(conferenceRoom);
        Building building = buildingDao.findBuilding(conferenceRoom.getBuilding());
        if(building == null){
            throw new NotFoundException("building not exist");
        }
        conferenceRoom.setBuilding(building);
        conferenceRoomDao.persist(conferenceRoom);
    }

    @Transactional
        public List<ConferenceRoom> getAllConferenceRooms(){
            return conferenceRoomDao.getAll();
    }

    @Transactional
    public List<ConferenceRoom> getPrioritized(){
        return conferenceRoomDao.getPrioritized();
    }

    @Transactional
    public void setClosed(ConferenceRoom conferenceRoom){
        conferenceRoom.setState(State.CLOSED);
        conferenceRoomDao.update(conferenceRoom);
    }

    @Transactional
    public void setOpen(ConferenceRoom conferenceRoom){
        conferenceRoom.setState(State.OPEN);
        conferenceRoomDao.update(conferenceRoom);
    }

    @Transactional
    public ConferenceRoom findById(Integer id){
        return conferenceRoomDao.find(id);
    }

    @Transactional
    public void setPrioritization(ConferenceRoom conferenceRoom,boolean var){
        conferenceRoom.setPrioritization(var);
        conferenceRoomDao.update(conferenceRoom);
    }
}
