package cvut.reservation.system.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.util.*;

@Entity
public class Reservation extends AbstractEntity {

    @Basic(optional = false)
    @Column(nullable = false)
    private Date dateOfReservationsCreation;

    //mappedBy = "customer_id"
    @JsonIgnore
    @OneToOne( optional = false)
    private Customer owner;

    @OneToMany
    @JoinColumn(nullable = false, name = "reservationItem_id")
    private List<ReservationItem> reservationItems;

    public void addItem(ReservationItem item) {
        Objects.requireNonNull(item);
        if (reservationItems == null) {
            this.reservationItems = new ArrayList<>();
        }
    }

    public void removeItem(ReservationItem item) {
        Objects.requireNonNull(item);
        final Iterator<ReservationItem> it = reservationItems.iterator();
        while (it.hasNext()) {
            final ReservationItem curr = it.next();
            if (curr.getId().equals(item.getId())) {
                it.remove();
                break;
            }
        }
    }

    @Override
    public String toString() {
        return "Cart{" +
                "items in reservation =" + reservationItems +
                "}";
    }

    public Date getDateOfReservationsCreation() {
        return dateOfReservationsCreation;
    }


    public List<ReservationItem> getReservationItems() {
        return reservationItems;
    }

    public void setDateOfReservationsCreation(Date dateOfReservationsCreation) {
        this.dateOfReservationsCreation = dateOfReservationsCreation;
    }

    public void setReservationItems(List<ReservationItem> reservationItems) {
        this.reservationItems = reservationItems;
    }

    public Customer getOwner() {
        return owner;
    }
}


