package be.kdg.mf.water.services;

import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.repositorys.InspectionOperationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class InspectionOperationService {

    private final InspectionOperationRepository inspectionOperationRepository;


    public InspectionOperationService(InspectionOperationRepository inspectionOperationRepository) {
        this.inspectionOperationRepository = inspectionOperationRepository;
    }



    // Retrieve open inspection operations
    public List<InspectionOperation> getOpenInspectionOperations() {
        log.info("Retrieving open inspection operations");
        var openInspections = inspectionOperationRepository.findOpenInspectionOperations();

        if (openInspections.isEmpty()) {
            log.info("No open inspection operations found");
            throw new RuntimeException("No open inspections found");
        }



        return openInspections;
    }

    // Retrieve completed inspection operations
    public List<InspectionOperation> getCompletedInspectionOperations() {
        log.info("Retrieving completed inspection operations");
        var completedInspections = inspectionOperationRepository.findCompletedInspectionOperations();

        if (completedInspections.isEmpty()) {
            log.info("No completed inspection operations found");
            throw new RuntimeException("No completed inspections found");
        }

        return completedInspections;

    }


}
