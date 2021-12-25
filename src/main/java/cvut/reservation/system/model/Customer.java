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

    @Basic(optional = false)
    @Column(nullable = false)
    private Position position;

    @OneToOne(cascade =  {CascadeType.PERSIST, CascadeType.REMOVE})
    private Reservation reservation;


    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public boolean isAdmin() {
        return position == Position.ADMIN;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = this.reservation;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
