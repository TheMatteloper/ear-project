package service;

import dao.ReservationDao;
import dao.ReservationItemDao;
import model.Reservation;
import model.ReservationItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class ReservationService {

    private final ReservationDao dao;

    private final ReservationItemDao itemDao;

    @Autowired
    public ReservationService(ReservationDao dao, ReservationItemDao itemDao) {
        this.dao = dao;
        this.itemDao = itemDao;
    }

    /**
     *Adds specified ReservationItem into specified Reservation
     */

    @Transactional
    public void addItem(Reservation reservation, ReservationItem itemToAdd) {
        Objects.requireNonNull(reservation);
        Objects.requireNonNull(itemToAdd);

        reservation.addItem(itemToAdd);
        dao.update(reservation);

    }

    @Transactional
    public void removeItem(Reservation reservation, ReservationItem toRemove) {
        Objects.requireNonNull(reservation);
        Objects.requireNonNull(toRemove);

        reservation.removeItem(toRemove);
        dao.update(reservation);
    }

    //napsat service na zmenu stavu mistnosti na bud volna nebo obsazena
    //doresit - jak to bude s casem ...
}