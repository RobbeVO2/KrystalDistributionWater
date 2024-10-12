package be.kdg.mf.water.controllers.api;


import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.dto.BunkerOperationDto;
import be.kdg.mf.water.services.BunkerOperationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BunkerOperationsController {

    private final BunkerOperationService bunkerOperationService;


    public BunkerOperationsController(BunkerOperationService bunkerOperationService) {
        this.bunkerOperationService = bunkerOperationService;
    }


    @PostMapping("/schedule-bunker-operation")
    public ResponseEntity<String> scheduleBunkerOperation(@RequestBody BunkerOperationDto bunkerOperationDto) {

        String result = bunkerOperationService.scheduleBunkerOperationForShip(bunkerOperationDto);

        if (result.equals("Bunker operation successfully scheduled.")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }


    @GetMapping("/bunker-operations/today")
    public ResponseEntity<List<BunkerOperation>> getBunkerOperationsForToday() {
        List<BunkerOperation> bunkerOperations = bunkerOperationService.getBunkerOperationsForToday();

        if (bunkerOperations.isEmpty()) {
            return ResponseEntity.noContent().build();  // 204 if no operations found
        }

        return ResponseEntity.ok(bunkerOperations);  // 200 OK with the list of bunker operations
    }





}
