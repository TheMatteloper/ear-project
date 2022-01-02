package cvut.reservation.system.rest;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.RoomManager;
import cvut.reservation.system.rest.util.RestUtils;
import cvut.reservation.system.service.RoomManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/room_manager")
public class RoomManagerController {

    private final RoomManagerService roomManagerService;

    @Autowired
    public RoomManagerController(RoomManagerService roomManagerService){
        this.roomManagerService = roomManagerService;
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createRoomManager(@RequestBody RoomManager roomManager){
        roomManagerService.persist(roomManager);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/current");
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ROLE_ROOM_MANAGER')")
    @PutMapping(value = "/add/{id}")
    public void addRoom(@PathVariable Integer id){
        roomManagerService.addConferenceRoomToPersonnel(id);
    }

    @PreAuthorize("hasAnyRole('ROLE_ROOM_MANAGER')")
    @PutMapping(value = "/remove/{id}")
    public void removeRoom(@PathVariable Integer id){
        roomManagerService.removeConferenceRoomFromPersonnel(id);
    }

}
