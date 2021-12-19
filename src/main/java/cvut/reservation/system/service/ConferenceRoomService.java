package cvut.reservation.system.service;

import cvut.reservation.system.dao.BuildingDao;
import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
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

    @Transactional
    public void createConferenceRoom(ConferenceRoom conferenceRoom, Building building){
        Objects.requireNonNull(conferenceRoom);
        Objects.requireNonNull(building);
        conferenceRoom.setBuilding(building);

        conferenceRoomDao.persist(conferenceRoom);
        if(!buildingDao.exists(building.getId())){
            buildingDao.persist(building);
            conferenceRoomDao.update(conferenceRoom);
        }

    }
}
