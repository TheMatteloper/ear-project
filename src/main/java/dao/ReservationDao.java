package dao;

import model.Reservation;
import org.springframework.stereotype.Repository;

@Repository
public class ReservationDao extends BaseDao<Reservation>{

    public ReservationDao() {
        super(Reservation.class);
    }
}
