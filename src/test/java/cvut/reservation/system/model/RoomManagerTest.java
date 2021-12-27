package cvut.reservation.system.model;

import cvut.reservation.system.enums.Position;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.RoomManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class RoomManagerTest {

    @Test
    public void addConferenceRoom(){
        final ConferenceRoom conferenceRoom = new ConferenceRoom();
        conferenceRoom.setName("ca");
        conferenceRoom.setId(10);
        final RoomManager roomManager = new RoomManager();
        //roomManager.setPosition(Position.RECEPTIONIST);
        roomManager.addConferenceRoom(conferenceRoom);
        assertTrue(roomManager.getConferenceRoom().isEmpty());
    }
}

