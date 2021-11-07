package dao;

import model.ReservationItem;
import org.springframework.stereotype.Repository;

@Repository
public class ReservationItemDao extends BaseDao<ReservationItem> {

    public ReservationItemDao() {
        super(ReservationItem.class);
    }
}
