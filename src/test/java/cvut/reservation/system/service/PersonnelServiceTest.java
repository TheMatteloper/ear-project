package cvut.reservation.system.service;

import cvut.reservation.system.enums.Position;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.model.Personnel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@Disabled
@SpringBootTest
@Transactional
@TestPropertySource(locations = "classpath:application-test.properties")
public class PersonnelServiceTest {

    @PersistenceContext
    private EntityManager em;

    @Autowired
    private PersonnelService sut;

    @Test
    public void addConferenceRoom(){
        final ConferenceRoom conferenceRoom = new ConferenceRoom();
        conferenceRoom.setName("ca");
        conferenceRoom.setId(10);
        em.persist(conferenceRoom);

        final Personnel personnel = new Personnel();
        personnel.setId(2);
        personnel.setPosition(Position.ROOM_MANAGER);
        sut.addConferenceRoomToPersonnel(conferenceRoom,personnel);

        final Personnel result = em.find(Personnel.class,personnel.getId());
        assertFalse( result.getConferenceRoom().isEmpty());

    }

}
