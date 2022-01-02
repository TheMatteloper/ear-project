package cvut.reservation.system.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.util.*;

@Entity
public class Reservation extends AbstractEntity {




    //mappedBy = "customer_id"
    @JsonIgnore
    @OneToOne( optional = false)
    private Customer owner;


    @OneToMany(cascade = CascadeType.ALL)
    private List<ReservationItem> reservationItems;

    public void addItem(ReservationItem item) {
        Objects.requireNonNull(item);
        if (reservationItems == null) {
            this.reservationItems = new ArrayList<>();
        }
        reservationItems.add(item);
    }

    public void removeItem(ReservationItem item) {
        Objects.requireNonNull(item);
        final Iterator<ReservationItem> it = reservationItems.iterator();
        while (it.hasNext()) {
            final ReservationItem curr = it.next();
            if(checkTimeSlots(curr.getTimeSlots().get(0),item.getTimeSlots().get(0))){
                it.remove();
                break;
            }

        }
    }

    public boolean checkTimeSlots(TimeSlot t,TimeSlot t1){
       if(t.getDateTo().equals(t1.getDateTo()) && t.getDateFrom().equals(t1.getDateFrom())){
           return true;
       }
       return false;
    }

    public void deleteReservation(){
        this.reservationItems.clear();
    }

    @Override
    public String toString() {
        return "Cart{" +
                "items in reservation =" + reservationItems +
                "}";
    }


    public List<ReservationItem> getReservationItems() {
        return reservationItems;
    }


    public void setReservationItems(List<ReservationItem> reservationItems) {
        this.reservationItems = reservationItems;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }
}


