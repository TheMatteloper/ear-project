package cvut.reservation.system.rest;

import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.service.ConferenceRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/conference_rooms")
public class ConferenceRoomController {

    private final ConferenceRoomService conferenceRoomService;

    @Autowired
    public ConferenceRoomController(ConferenceRoomService conferenceRoomService) {
        this.conferenceRoomService = conferenceRoomService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ConferenceRoom> getAll() {
        return conferenceRoomService.getAllConferenceRooms();
    }
}
