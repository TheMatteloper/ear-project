package cvut.reservation.system.model;

import cvut.reservation.system.enums.Position;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;
import java.util.*;

@Entity
public class Personnel extends Person {

    private Date dateOfStart;
    private Integer wagePerHour;
    private Position position;

    @ManyToMany
    private List<ConferenceRoom> conferenceRooms;

    public Date getDateOfStart() {
        return dateOfStart;
    }

    public void setDateOfStart(Date dateOfStart) {
        this.dateOfStart = dateOfStart;
    }

    public Integer getWagePerHour() {
        return wagePerHour;
    }

    public void setWagePerHour(Integer wagePerHour) {
        this.wagePerHour = wagePerHour;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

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
        if(position != Position.ROOM_MANAGER){
            //can not manage rooms
            return;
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
        if(position != Position.ROOM_MANAGER){
            //can not manage rooms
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
