package cvut.reservation.system.model;



import cvut.reservation.system.enums.Position;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "CUSTOMER")
@NamedQueries({
        @NamedQuery(name = "Customer.findByUsername", query = "SELECT p FROM Customer p WHERE p.username = :username")
})
public class Customer extends Person {



    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private Reservation reservation;


}
