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

    @Autowired
    public BuildingService(BuildingDao buildingDao){
        this.buildingDao = buildingDao;
    }

    @Transactional
    public void createBuilding(Building building){
        Objects.requireNonNull(building);
        buildingDao.persist(building);
    }

    @Transactional
    public Building getById(Integer id){
        return buildingDao.find(id);
    }

}
