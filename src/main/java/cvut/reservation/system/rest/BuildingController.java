package cvut.reservation.system.rest;


import cvut.reservation.system.model.Building;
import cvut.reservation.system.model.ConferenceRoom;
import cvut.reservation.system.rest.util.RestUtils;
import cvut.reservation.system.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@PreAuthorize("hasAnyRole('POZICE_ADMIN','POZICE_RECEPNI')")
@RequestMapping("/rest/building")
public class BuildingController {

    private final BuildingService buildingService;

    @Autowired
    public BuildingController(BuildingService buildingService){
        this.buildingService = buildingService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createBuilding(@RequestBody Building building) {
        buildingService.createBuilding(building);
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", building.getId());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

}
