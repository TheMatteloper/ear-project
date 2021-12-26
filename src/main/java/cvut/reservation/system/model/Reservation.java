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
       /* final Optional<ReservationItem> existing = reservationItems.stream().filter(it -> it.getId()
                .equals(item.getId())).findAny();
        if (existing.isPresent()) {
            System.err.println("Item is already in the reservation"); //zbytecne
        } else {*/
            //reservationItems.add(item);
        //} //tady je otazka jestli vubec toto musime resit, protoze u nas je jenom 1 vec, ale spise budeme muset resit casy
        //nevim jestli je to tady misto pro logiku typu jestlize udelam 1 rezervaci na 8:30 do 9:00 do mistnosti m1
        //a pak si udelam druhou na 8:15 do 8:40 do mistnosti m1 tak to by nemelo povolit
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


