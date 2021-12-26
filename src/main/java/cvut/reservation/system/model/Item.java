package cvut.reservation.system.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "ITEM_TYPE")
public abstract class Item extends AbstractEntity{


    private Integer cost;

    @ManyToOne
    @JoinColumn(nullable = false)
    private ConferenceRoom conferenceRoom;

    @OneToMany
    @JoinColumn(name = "timeslot_id")
    private List<TimeSlot> timeSlots;


    public Integer getCost() {
        return cost;
    }

    public void setCost(Integer cost) {
        this.cost = cost;
    }

    public ConferenceRoom getConferenceRooms() {
        return conferenceRoom;
    }

    public void setConferenceRooms(ConferenceRoom conferenceRoom) {
        this.conferenceRoom = conferenceRoom;
    }
}
