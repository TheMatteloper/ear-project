package model;

import cvut.reservation.system.enums.Position;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.Personnel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class PersonnelTest {

    @Test
    public void addConferenceRoom(){
        final ConferenceRoom conferenceRoom = new ConferenceRoom();
        conferenceRoom.setName("ca");
        conferenceRoom.setId(10);
        final Personnel personnel = new Personnel();
        personnel.setPosition(Position.RECEPTIONIST);
        personnel.addConferenceRoom(conferenceRoom);
        assertTrue(personnel.getConferenceRoom().isEmpty());
    }
}
