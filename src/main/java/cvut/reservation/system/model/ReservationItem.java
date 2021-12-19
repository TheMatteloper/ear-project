package cvut.reservation.system.model;

import javax.persistence.*;
import java.util.List;

@Entity
public class ReservationItem extends AbstractEntity {

    /*@Id
    @GeneratedValue
    private Integer id;*/

    //private Date from;
    //private Date to;
    private Integer cost;

    @ManyToOne
    private ConferenceRoom conferenceRoom;

    //mappedBy = "ReservationItem"
    @OneToMany()
    private List<TimeSlot> timeSlots;


    /*
    public Date getFrom() {
        return from;
    }

    public void setFrom(Date from) {
        this.from = from;
    }

    public Date getTo() {
        return to;
    }

    public void setTo(Date to) {
        this.to = to;
    }
     */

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