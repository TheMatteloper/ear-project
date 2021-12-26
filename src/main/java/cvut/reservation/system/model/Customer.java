package cvut.reservation.system.model;



import cvut.reservation.system.enums.Position;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "CUSTOMER")
public class Customer extends Person {


    @OneToMany(cascade = CascadeType.PERSIST, orphanRemoval = true)
    @JoinColumn(name = "reservation_id")
    private List<Reservation> reservations;

    public Position getPosition() {
        return position;
    }

    //mozna zustane, nevim security
    @Basic(optional = false)
    @Column(nullable = false)
    private Position position;


    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

}
