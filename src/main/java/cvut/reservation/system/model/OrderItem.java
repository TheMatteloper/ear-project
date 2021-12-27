package cvut.reservation.system.model;

import javax.persistence.*;

@Entity
@NamedQueries(
        {@NamedQuery(name = "OrderItem.findByConferenceRoom", query = "SELECT c FROM Order c " +
                "WHERE :conferenceRoom = OrderItem.conferenceRoom")}
)
@DiscriminatorValue("ORDER")
public class OrderItem extends Item{

        public OrderItem() {
        }

        public OrderItem(Item other) {
            setConferenceRoom(other.getConferenceRoom());
            setCost(other.getCost());
            setId(other.getId());
        }


}
