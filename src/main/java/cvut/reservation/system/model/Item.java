package cvut.reservation.system.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "ITEM_TYPE")
public abstract class Item extends AbstractEntity{

    @JsonIgnore
    private Integer cost;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(nullable = false)
    private ConferenceRoom conferenceRoom;

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlot> timeSlots) {
        this.timeSlots = timeSlots;
    }

    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "timeslot_id")
    @OrderBy("dateFrom")
    private List<TimeSlot> timeSlots;


    public Integer getCost() {
        return cost;
    }

    public void setCost(Integer cost) {
        this.cost = cost;
    }

    public ConferenceRoom getConferenceRoom() {
        return conferenceRoom;
    }

    public void setConferenceRoom(ConferenceRoom conferenceRoom) {
        this.conferenceRoom = conferenceRoom;
    }
}
