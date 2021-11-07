package dao;

import model.Building;
import model.Reservation;
import org.springframework.stereotype.Repository;

@Repository
public class BuildingDao extends BaseDao<Building> {

    public BuildingDao() {
        super(Building.class);
    }
}
