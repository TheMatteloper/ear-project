package model;

import enums.Position;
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
