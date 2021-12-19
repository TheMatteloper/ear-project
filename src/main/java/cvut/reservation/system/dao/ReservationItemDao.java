package cvut.reservation.system.dao;

import cvut.reservation.system.model.ReservationItem;
import org.springframework.stereotype.Repository;

@Repository
public class ReservationItemDao extends BaseDao<ReservationItem> {

    public ReservationItemDao() {
        super(ReservationItem.class);
    }
}
