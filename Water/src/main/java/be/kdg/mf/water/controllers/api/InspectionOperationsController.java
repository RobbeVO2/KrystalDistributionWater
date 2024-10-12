package be.kdg.mf.water.controllers.api;


import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.services.InspectionOperationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InspectionOperationsController {

    private final InspectionOperationService inspectionOperationService;


    public InspectionOperationsController(InspectionOperationService inspectionOperationService) {
        this.inspectionOperationService = inspectionOperationService;
    }

    @GetMapping("/inspection-Operations/open")
    public ResponseEntity<List<InspectionOperation>> getOpenInspectionOperations() {
        List<InspectionOperation> operations = inspectionOperationService.getOpenInspectionOperations();

        // 404 list is null
        if (operations == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // 204 list is empty
        if (operations.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // 200
        return ResponseEntity.ok(operations);
    }

    // Endpoint to get completed inspections
    @GetMapping("/inspection-Operations/completed")
    public ResponseEntity<List<InspectionOperation>> getCompletedInspectionOperations() {
        List<InspectionOperation> operations = inspectionOperationService.getCompletedInspectionOperations();

        // 404 list is null
        if (operations == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // 204 list is empty
        if (operations.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // 200 list has content
        return ResponseEntity.ok(operations);
    }



}
