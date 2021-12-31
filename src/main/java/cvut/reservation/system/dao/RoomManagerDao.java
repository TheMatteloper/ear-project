package cvut.reservation.system.dao;

import cvut.reservation.system.model.Person;
import cvut.reservation.system.model.RoomManager;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;



@Repository
public class RoomManagerDao extends BaseDao<RoomManager> {

    public RoomManagerDao() {
        super(RoomManager.class);
    }

    public RoomManager findByUsername(String username) {
        try {
            return em.createNamedQuery("RoomManger.findByUsername", RoomManager.class).setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
