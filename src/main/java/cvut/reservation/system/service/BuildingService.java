package cvut.reservation.system.service;

import cvut.reservation.system.dao.BuildingDao;
import cvut.reservation.system.dao.ConferenceRoomDao;
import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;

@Service
public class BuildingService {

    private final BuildingDao buildingDao;

    private final ConferenceRoomDao conferenceRoomDao;

    @Autowired
    public BuildingService(BuildingDao buildingDao, ConferenceRoomDao conferenceRoomDao){
        this.buildingDao = buildingDao;
        this.conferenceRoomDao = conferenceRoomDao;
    }

    @Transactional
    public void createBuilding(Building building){
        Objects.requireNonNull(building);
        buildingDao.persist(building);
    }

    @Transactional
    public void deleteBuilding(Building building){
        Objects.requireNonNull(building);
        final List<ConferenceRoom> list = conferenceRoomDao.findByBuilding(building);
        //možná jenom změnit stav
        for(ConferenceRoom c: list){
            conferenceRoomDao.remove(c);
            //c.delete();
        }
        buildingDao.remove(building);
    }
}
