package cvut.reservation.system.rest;

import cvut.reservation.system.enums.State;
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

    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createConferenceRoom(@RequestBody ConferenceRoom conferenceRoom) {
        conferenceRoomService.createConferenceRoom(conferenceRoom);

        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", conferenceRoom.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @GetMapping
    public List<ConferenceRoom> getConferenceRooms(){
        return conferenceRoomService.getAllConferenceRooms();
    }

    @GetMapping(value = "/prioritized")
    public List<ConferenceRoom> getPrioritizedConferenceRooms(){
        return conferenceRoomService.getPrioritized();
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_ROOM_MANAGER')")
    @PutMapping(value = "/{id}/{val}")
    @ResponseStatus(HttpStatus.CREATED)
    public void setState(@PathVariable Integer id,@PathVariable State val){
        if(val == State.OPEN){
            conferenceRoomService.setOpen(conferenceRoomService.findById(id));
        }else {
            conferenceRoomService.setClosed(conferenceRoomService.findById(id));
        }
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_ROOM_MANAGER')")
    @PutMapping(value = "/{id}/{val}/prioritization")
    @ResponseStatus(HttpStatus.CREATED)
    public void setPrioritization(@PathVariable Integer id,@PathVariable Boolean val){
        conferenceRoomService.setPrioritization(conferenceRoomService.findById(id),val);
    }
}
