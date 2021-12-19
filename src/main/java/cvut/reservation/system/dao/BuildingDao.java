package cvut.reservation.system.dao;

import cvut.reservation.system.model.Building;
import org.springframework.stereotype.Repository;

@Repository
public class BuildingDao extends BaseDao<Building> {

    public BuildingDao() {
        super(Building.class);
    }
}
