package cvut.reservation.system.model;

import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Disabled
public class ConferenceRoomTest {

    @Test
    public void addBuilding(){
        final ConferenceRoom conferenceRoom = new ConferenceRoom();
        conferenceRoom.setName("ca");
        conferenceRoom.setId(10);
        final Building building = new Building();
        building.setName("b");
        building.setId(15);
        conferenceRoom.setBuilding(building);
        assertEquals(building, conferenceRoom.getBuilding());

    }
}

