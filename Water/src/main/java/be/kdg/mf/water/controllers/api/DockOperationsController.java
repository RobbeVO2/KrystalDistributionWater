package be.kdg.mf.water.controllers.api;


import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.dto.DockOperationDto;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.services.DockOperationService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api")
public class DockOperationsController {

    private final DockOperationService dockOperationService;


    public DockOperationsController(DockOperationService shipAndPOsService) {
        this.dockOperationService = shipAndPOsService;
    }


    //initialize dock operation by registering ship and purchase order
    @PostMapping("/dockOperation/Initialize")
    @PreAuthorize("hasAuthority('scheepskapitein')")
    @Transactional
    public ResponseEntity<Void> registerShipAndPOAndInitializeDockOperation(@RequestBody @Valid ShipDto shipDto) {
        try {
            log.info("Initializing dock operation for ship with number: {}", shipDto.getShipNumber());
            boolean isInitialized = dockOperationService.RegisterShipAndPOAndInitializeDockOperation(shipDto);
            if (isInitialized) {
                // If the operation is successful, return HTTP 201 (Created)
                log.info("Dock operation initialized for ship with number: {}", shipDto.getShipNumber());
                return ResponseEntity.status(HttpStatus.CREATED).build();
            } else {
                // If the operation fails due to a conflict (e.g., PO already exists), return HTTP 409 (Conflict)
                log.info("Dock operation already exists for ship with number: {}", shipDto.getShipNumber());
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
        } catch (EntityNotFoundException e) {
            // If related entities (e.g., Ship, PO) are not found, return HTTP 404 (Not Found)
            log.error("Dock operation initialization failed for ship with number: {} due to not found entity", shipDto.getShipNumber());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            // For other errors, return HTTP 500 (Internal Server Error)
            log.error("Dock operation initialization for ship : {} failed due to an internal server error", shipDto.getShipNumber());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/dockOperation/{dockOperationId}/startLoading")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    public ResponseEntity<String> startLoading(@PathVariable Long dockOperationId) {
        log.info("Successfully received request to start loading for dock operation with id: {}", dockOperationId);
        try {
            dockOperationService.StartLoading(dockOperationId);
            log.info("Loading started for dock operation with id: {}", dockOperationId);
            return ResponseEntity.ok("Loading started, dock operation marked as in progress.");
        } catch (Exception e) {
            log.error("Loading start failed for dock operation with id: {}", dockOperationId);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //complete loading operation
    @PostMapping("/dockOperation/{dockOperationId}/completeLoading")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    @Transactional
    public ResponseEntity<String> completeLoading(@PathVariable Long dockOperationId) {
        log.info("Successfully received request to complete loading for dock operation with id: {}", dockOperationId);
        try {
            dockOperationService.CompleteLoading(dockOperationId);
            log.info("Loading completed for dock operation with id: {}", dockOperationId);
            return ResponseEntity.ok("Loading completed, dock operation marked as finished.");
        } catch (Exception e) {
            log.error("Loading completion failed for dock operation with id: {}", dockOperationId);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //Retrieve all data of a dock operation
    @GetMapping("/ship/{shipNumber}/dockOperation/latest")
    @PreAuthorize("hasAuthority('scheepskapitein')")
    public ResponseEntity<DockOperationDto> getLatestDockOperation(@PathVariable String shipNumber) {
        Optional<DockOperation> dockOperation = dockOperationService.getLatestDockOperation(shipNumber);
        log.info("Retrieving latest dock operation for ship with number: {}", shipNumber);
        if (dockOperation.isPresent()) {
            DockOperationDto dto = dockOperationService.toDTO(dockOperation.get());
            return ResponseEntity.ok(dto);
        } else {
            log.info("No dock operation found for ship with number: {}", shipNumber);
            return ResponseEntity.notFound().build();
        }
    }



}
