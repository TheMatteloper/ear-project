package cvut.reservation.system.model;



import cvut.reservation.system.enums.Position;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "CUSTOMER")
public class Customer extends Person {


    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private Reservation reservation;

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    //mozna zustane, nevim security
    @Basic(optional = false)
    @Column(nullable = false)
    private Position position;



}
