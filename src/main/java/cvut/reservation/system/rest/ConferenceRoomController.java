package cvut.reservation.system.rest;

import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.rest.util.RestUtils;
import cvut.reservation.system.service.BuildingService;
import cvut.reservation.system.service.ConferenceRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/conference_rooms")
public class ConferenceRoomController {

    private final ConferenceRoomService conferenceRoomService;

    private final BuildingService buildingService;

    @Autowired
    public ConferenceRoomController(ConferenceRoomService conferenceRoomService, BuildingService buildingService) {
        this.conferenceRoomService = conferenceRoomService;
        this.buildingService = buildingService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ConferenceRoom> getAll() {
        return conferenceRoomService.getAllConferenceRooms();
    }

    @PostMapping(value = "/{id}/create",consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createConferenceRoom(@PathVariable Integer id,@RequestBody ConferenceRoom conferenceRoom) {
        buildingService.getById(id);
        //to do
        conferenceRoomService.createConferenceRoom(conferenceRoom);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", conferenceRoom.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }
}
