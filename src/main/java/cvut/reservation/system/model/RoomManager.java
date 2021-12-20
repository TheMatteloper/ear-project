package cvut.reservation.system.model;

import cvut.reservation.system.enums.Position;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import java.util.*;

@Entity
public class RoomManager extends Person {

    @ManyToMany
    @JoinColumn(nullable = false)
    private List<ConferenceRoom> conferenceRooms;

    public List<ConferenceRoom> getConferenceRoom() {
        return conferenceRooms;
    }

    public void setConferenceRoom(List<ConferenceRoom> conferenceRoom) {
        this.conferenceRooms = conferenceRoom;
    }

    public void addConferenceRoom(ConferenceRoom conferenceRoom){
        Objects.requireNonNull(conferenceRoom);
        if(conferenceRooms == null){
            conferenceRooms = new ArrayList<>();
        }

        if(conferenceRooms.size() > 4){
            //too many rooms
            return;
        }
        final Optional<ConferenceRoom> existing = conferenceRooms.stream().filter(it -> it.getId()
                .equals(conferenceRoom.getId())).findAny();
        if(existing.isPresent()){
            //cvut.reservation.system.exception,log
            return;
        }else {
            conferenceRooms.add(conferenceRoom);
        }
    }

    public void removeConferenceRoom(ConferenceRoom conferenceRoom){
        Objects.requireNonNull(conferenceRoom);
        if(conferenceRooms == null){
            //can not delete
            return;
        }


        final Optional<ConferenceRoom> existing = conferenceRooms.stream().filter(it -> it.getId()
                .equals(conferenceRoom.getId())).findAny();
        if(existing.isPresent()){
            conferenceRooms.remove(conferenceRoom);
        }else {
            //not contains
        }
    }
}
