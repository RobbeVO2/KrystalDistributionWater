package be.kdg.mf.water.services;

import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.repositorys.InspectionOperationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InspectionOperationService {

    private final InspectionOperationRepository inspectionOperationRepository;


    public InspectionOperationService(InspectionOperationRepository inspectionOperationRepository) {
        this.inspectionOperationRepository = inspectionOperationRepository;
    }



    // Retrieve open inspection operations
    public List<InspectionOperation> getOpenInspectionOperations() {

        var openInspections = inspectionOperationRepository.findOpenInspectionOperations();

        if (openInspections.isEmpty()) {
            throw new RuntimeException("No open inspections found");
        }



        return openInspections;
    }

    // Retrieve completed inspection operations
    public List<InspectionOperation> getCompletedInspectionOperations() {

        var completedInspections = inspectionOperationRepository.findCompletedInspectionOperations();

        if (completedInspections.isEmpty()) {
            throw new RuntimeException("No completed inspections found");
        }

        return completedInspections;

    }


}
