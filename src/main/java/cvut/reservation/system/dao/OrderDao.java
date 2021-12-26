package cvut.reservation.system.dao;

import cvut.reservation.system.model.Order;

public class OrderDao extends BaseDao<Order> {

    public OrderDao() {
        super(Order.class);
    }
}
