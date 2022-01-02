package cvut.reservation.system.model;

import javax.persistence.*;
import java.util.List;

@Entity
@NamedQueries(
        {@NamedQuery(name = "ReservationItem.findByConferenceRoom", query = "SELECT c FROM ReservationItem c " +
                "WHERE :conferenceRoom = c.conferenceRoom ")}
)
public class ReservationItem extends Item {

}