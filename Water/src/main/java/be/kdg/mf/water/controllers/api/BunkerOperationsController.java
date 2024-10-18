package be.kdg.mf.water.controllers.api;


import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.dto.BunkerOperationDto;
import be.kdg.mf.water.services.BunkerOperationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class BunkerOperationsController {

    private final BunkerOperationService bunkerOperationService;


    public BunkerOperationsController(BunkerOperationService bunkerOperationService) {
        this.bunkerOperationService = bunkerOperationService;
    }


    @PostMapping("/bunkerOperation/schedule")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    public ResponseEntity<String> scheduleBunkerOperation(@RequestBody BunkerOperationDto bunkerOperationDto) {

        log.info("Successfully received request to schedule bunker operation");
        String result = bunkerOperationService.scheduleBunkerOperationForShip(bunkerOperationDto);
        if (result.equals("Bunker operation successfully scheduled.")) {
            log.info("The bunker operation was scheduled for ship with number: {} and start time: {}", bunkerOperationDto.getShipNumber(), bunkerOperationDto.getStartTime());
            return ResponseEntity.ok(result);
        } else {
            log.error(result);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }


    @GetMapping("/bunkerOperations/today")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    public ResponseEntity<List<BunkerOperation>> getBunkerOperationsForToday() {
        log.info("successfully received request for bunker operations for today");
        List<BunkerOperation> bunkerOperations = bunkerOperationService.getBunkerOperationsForToday();
        if (bunkerOperations.isEmpty()) {
            log.info("No bunker operations found for today");
            return ResponseEntity.noContent().build();  // 204 if no operations found
        }

        log.info("Bunker operations found for today: {}", bunkerOperations.size());
        return ResponseEntity.ok(bunkerOperations);  // 200 OK with the list of bunker operations
    }





}
