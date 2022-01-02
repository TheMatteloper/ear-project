package cvut.reservation.system.dao;

import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;
import java.util.List;
import java.util.Objects;

@Repository
public class BuildingDao extends BaseDao<Building> {

    public BuildingDao() {
        super(Building.class);
    }

    public Building findBuilding(Building building) {
        Objects.requireNonNull(building);
        try{
            return em.createNamedQuery("Building.findBuilding", Building.class).setParameter("name", building.getName())
                .setParameter("address", building.getAddress())
                .getSingleResult();

        }catch (NoResultException e){
            return null;
        }


    }
}
