package cvut.reservation.system.model;



import javax.persistence.*;
import java.util.List;

@Entity
public class Customer extends Person {


    @OneToMany(cascade = CascadeType.PERSIST, orphanRemoval = true)
    @JoinColumn(name = "reservation_id")
    private List<Reservation> reservations;


    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
}
