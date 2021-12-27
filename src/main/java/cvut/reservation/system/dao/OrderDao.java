package cvut.reservation.system.dao;

import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.Order;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class OrderDao extends BaseDao<Order> {

    public OrderDao() {
        super(Order.class);
    }

    public List<Order> findAll() {
        return em.createNamedQuery("Order.findAll",Order.class)
                .getResultList();

    }
}
