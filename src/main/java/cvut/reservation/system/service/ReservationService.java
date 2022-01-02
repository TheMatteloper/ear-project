package cvut.reservation.system.service;

import cvut.reservation.system.dao.*;
import cvut.reservation.system.exception.NotFoundException;
import cvut.reservation.system.exception.OccupiedException;
import cvut.reservation.system.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class ReservationService {

    private final ReservationDao dao;
    private final OrderDao orderDao;
    private final ReservationItemDao itemDao;
    private final OrderItemDao orderItemDao;
    private final ConferenceRoomDao conferenceRoomDao;

    @Autowired
    public ReservationService(ReservationDao dao, ReservationItemDao itemDao, OrderDao orderDao,
                              OrderItemDao orderItemDao, ConferenceRoomDao conferenceRoomDao) {
        this.dao = dao;
        this.itemDao = itemDao;
        this.orderDao = orderDao;
        this.orderItemDao = orderItemDao;
        this.conferenceRoomDao = conferenceRoomDao;
    }

    /**
     *Adds specified ReservationItem into specified Reservation
     */

    @Transactional
    public void addItem(Reservation reservation, ReservationItem itemToAdd, Integer id) {
        Objects.requireNonNull(reservation);
        Objects.requireNonNull(itemToAdd);

        ConferenceRoom conferenceRoom = conferenceRoomDao.find(id);
        if(conferenceRoom == null){
            throw  new NotFoundException("ConferenceRoom not exist");
        }

        List<OrderItem> orderItemList = orderItemDao.findByConferenceRoom(conferenceRoom);
        for(OrderItem o: orderItemList){
            for(TimeSlot t: itemToAdd.getTimeSlots()){
                if(o.getTimeSlots().contains(t)){
                    throw new OccupiedException("occupied");
                }
            }
        }

        List<ReservationItem> reservationItemList = itemDao.findByConferenceRoom(conferenceRoom);
        for(ReservationItem o: reservationItemList){
            for(TimeSlot t: itemToAdd.getTimeSlots()){
                checkTimeSlots(o.getTimeSlots(),t);
            }
        }

        itemToAdd.setConferenceRoom(conferenceRoom);
        itemToAdd.setCost(itemToAdd.getTimeSlots().size() * 100);
        reservation.addItem(itemToAdd);
        dao.update(reservation);
    }

    public void checkTimeSlots(List<TimeSlot> list,TimeSlot timeSlot){
        for(TimeSlot t: list){
            if(timeSlot.getDateFrom().equals(t.getDateFrom()) && timeSlot.getDateTo().equals(t.getDateTo())){
                throw new OccupiedException("occupied");
            }
        }
    }

    @Transactional
    public void removeItem(Reservation reservation, ReservationItem toRemove) {
        Objects.requireNonNull(reservation);
        Objects.requireNonNull(toRemove);

        reservation.removeItem(toRemove);
        dao.update(reservation);
    }

    @Transactional
    public void persist(Reservation reservation){
        dao.persist(reservation);
    }

    @Transactional
    public void removeItems(Reservation reservation){
        reservation.deleteReservation();
        dao.update(reservation);
    }
}