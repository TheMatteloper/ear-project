package cvut.reservation.system.dao;

import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.Order;
import cvut.reservation.system.model.OrderItem;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderItemDao extends BaseDao<OrderItem> {

    public OrderItemDao() {
        super(OrderItem.class);
    }

    public List<OrderItem> findByConferenceRoom(ConferenceRoom conferenceRoom) {
        return em.createNamedQuery("OrderItem.findByConferenceRoom",OrderItem.class)
                .setParameter("conferenceRoom", conferenceRoom)
                .getResultList();

    }

}
