package be.kdg.mf.water.controllers.api;


import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.services.InspectionOperationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class InspectionOperationsController {

    private final InspectionOperationService inspectionOperationService;


    public InspectionOperationsController(InspectionOperationService inspectionOperationService) {
        this.inspectionOperationService = inspectionOperationService;
    }

    @GetMapping("/inspectionOperations/open")
    @PreAuthorize("hasAuthority('inspecteur')")
    public ResponseEntity<List<InspectionOperation>> getOpenInspectionOperations() {
        log.info("Successfully received request for retrieving open inspection operations");
        List<InspectionOperation> operations = inspectionOperationService.getOpenInspectionOperations();

        // 404 list is null
        if (operations == null) {
            log.info("No inspection operations found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // 204 list is empty
        if (operations.isEmpty()) {
            log.info("No open inspection operations found");
            return ResponseEntity.noContent().build();
        }

        // 200
        log.info("Inspection operations found: {}", operations.size());
        return ResponseEntity.ok(operations);
    }

    // Endpoint to get completed inspections
    @GetMapping("/inspectionOperations/completed")
    @PreAuthorize("hasAuthority('inspecteur')")
    public ResponseEntity<List<InspectionOperation>> getCompletedInspectionOperations() {
        log.info("Successfully received request for retrieving completed inspection operations");
        List<InspectionOperation> operations = inspectionOperationService.getCompletedInspectionOperations();

        // 404 list is null
        if (operations == null) {
            log.info("No inspection operations found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // 204 list is empty
        if (operations.isEmpty()) {
            log.info("No completed inspection operations found");
            return ResponseEntity.noContent().build();
        }

        // 200 list has content
        log.info("Inspection operations found: {}", operations.size());
        return ResponseEntity.ok(operations);
    }



}
