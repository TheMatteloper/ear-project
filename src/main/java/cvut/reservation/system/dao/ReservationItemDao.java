package cvut.reservation.system.dao;

import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.OrderItem;
import cvut.reservation.system.model.ReservationItem;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReservationItemDao extends BaseDao<ReservationItem> {

    public ReservationItemDao() {
        super(ReservationItem.class);
    }

    public List<ReservationItem> findByConferenceRoom(ConferenceRoom conferenceRoom) {
        return em.createNamedQuery("ReservationItem.findByConferenceRoom",ReservationItem.class)
                .setParameter("conferenceRoom", conferenceRoom)
                .getResultList();

    }
}
