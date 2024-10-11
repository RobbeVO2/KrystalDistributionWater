package be.kdg.mf.water.controllers.api;


import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.Status;
import be.kdg.mf.water.domain.dto.DockOperationDto;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.services.DockOperationService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class DockOperationsController {

    private final DockOperationService dockOperationService;


    public DockOperationsController(DockOperationService shipAndPOsService) {
        this.dockOperationService = shipAndPOsService;
    }


    //initialize dock operation by registering ship and purchase order
    @PostMapping("/Initialize-DockOperation")
    @Transactional
    public ResponseEntity<Void> registerShipAndPOAndInitializeDockOperation(@RequestBody @Valid ShipDto shipDto) {
        try {
            boolean isInitialized = dockOperationService.RegisterShipAndPOAndInitializeDockOperation(shipDto);

            if (isInitialized) {
                // If the operation is successful, return HTTP 201 (Created)
                return ResponseEntity.status(HttpStatus.CREATED).build();
            } else {
                // If the operation fails due to a conflict (e.g., PO already exists), return HTTP 409 (Conflict)
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
        } catch (EntityNotFoundException e) {
            // If related entities (e.g., Ship, PO) are not found, return HTTP 404 (Not Found)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            // For other errors, return HTTP 500 (Internal Server Error)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    //complete loading operation
    @PostMapping("/dockOperation/{dockOperationId}/completeLoading")
    @Transactional
    public ResponseEntity<String> completeLoading(@PathVariable Long dockOperationId) {
        try {
            dockOperationService.CompleteLoading(dockOperationId);
            return ResponseEntity.ok("Loading completed, dock operation marked as finished.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //Retrieve all data of a dock operation
    @GetMapping("/ship/{shipNumber}/latest-dock-operation")
    public ResponseEntity<DockOperationDto> getLatestDockOperation(@PathVariable String shipNumber) {
        Optional<DockOperation> dockOperation = dockOperationService.getLatestDockOperation(shipNumber);
        if (dockOperation.isPresent()) {
            DockOperationDto dto = dockOperationService.toDTO(dockOperation.get());
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }



}
