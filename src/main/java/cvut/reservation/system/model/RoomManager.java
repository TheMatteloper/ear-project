package cvut.reservation.system.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cvut.reservation.system.exception.EarException;
import cvut.reservation.system.exception.ValidationException;

import javax.persistence.*;
import java.util.*;

@NamedQueries({
        @NamedQuery(name = "RoomManger.findByUsername", query = "SELECT p FROM RoomManager p WHERE p.username = :username")
})
@Entity
public class RoomManager extends Person {

    @JsonIgnore
    @ManyToMany
    @JoinColumn(nullable = false)
    @OrderBy("name")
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
            throw new EarException("too many rooms");
        }

        final Optional<ConferenceRoom> existing = conferenceRooms.stream().filter(it -> it.getId()
                .equals(conferenceRoom.getId())).findAny();
        if(existing.isPresent()){
            throw  new ValidationException("already added");
        }else {
            conferenceRooms.add(conferenceRoom);
        }
    }

    public void removeConferenceRoom(ConferenceRoom conferenceRoom){
        Objects.requireNonNull(conferenceRoom);

        final Optional<ConferenceRoom> existing = conferenceRooms.stream().filter(it -> it.getId()
                .equals(conferenceRoom.getId())).findAny();
        if(existing.isPresent()){
            conferenceRooms.remove(conferenceRoom);
        }else {
            throw  new ValidationException("RooManger has not this conferenceRoom");
        }
    }

    public List<ConferenceRoom> getConferenceRooms() {
        return conferenceRooms;
    }

    public void setConferenceRooms(List<ConferenceRoom> conferenceRooms) {
        this.conferenceRooms = conferenceRooms;
    }


}
