package cvut.reservation.system.model;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Disabled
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

