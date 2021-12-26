package cvut.reservation.system.model;

import javax.persistence.*;

@Entity
@DiscriminatorValue("ORDER")
public class OrderItem extends Item{

        public OrderItem() {
        }

        public OrderItem(Item other) {
            setConferenceRooms(other.getConferenceRooms());
            setCost(other.getCost());
            setId(other.getId());
        }
}
