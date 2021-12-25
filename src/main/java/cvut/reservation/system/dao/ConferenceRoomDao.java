package cvut.reservation.system.dao;

import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class ConferenceRoomDao extends BaseDao<ConferenceRoom> {

    public ConferenceRoomDao(){
        super(ConferenceRoom.class);
    }

    public List<ConferenceRoom> findByBuilding(Building building) {
        Objects.requireNonNull(building);
        return em.createNamedQuery("ConferenceRoom.findByBuilding", ConferenceRoom.class).setParameter("category", building)
                .getResultList();

    }

    public List<ConferenceRoom> getAll(){
        return em.createNamedQuery("ConferenceRoom.getAll", ConferenceRoom.class).getResultList();
    }

    public List<ConferenceRoom> getPrioritized(){
        return em.createNamedQuery("ConferenceRoom.getPrioritized", ConferenceRoom.class)
                .getResultList();
    }
}
