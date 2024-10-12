package be.kdg.mf.water.services;

import be.kdg.mf.water.config.BunkerOperationsConfig;
import be.kdg.mf.water.domain.*;
import be.kdg.mf.water.domain.dto.DockOperationDto;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.repositorys.BunkerOperationRepository;
import be.kdg.mf.water.repositorys.DockOperationRepository;
import be.kdg.mf.water.repositorys.InspectionOperationRepository;
import be.kdg.mf.water.repositorys.ShipRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class DockOperationService {

    private final ShipRepository shipRepository;
    private final DockOperationRepository dockOperationRepository;

    private final InspectionOperationRepository inspectionOperationRepository;

    private final BunkerOperationRepository bunkerOperationRepository;

    private final BunkerOperationsConfig bunkerOperationsConfig;

    public DockOperationService(ShipRepository shipRepository, DockOperationRepository dockOperationRepository, InspectionOperationRepository inspectionOperationRepository, BunkerOperationRepository bunkerOperationRepository, BunkerOperationsConfig bunkerOperationsConfig) {
        this.shipRepository = shipRepository;
        this.dockOperationRepository = dockOperationRepository;
        this.inspectionOperationRepository = inspectionOperationRepository;
        this.bunkerOperationRepository = bunkerOperationRepository;
        this.bunkerOperationsConfig = bunkerOperationsConfig;
    }

    @Transactional
    public boolean RegisterShipAndPOAndInitializeDockOperation(ShipDto shipDto) throws Exception {
        try {
            // Check if ship exists
            Optional<Ship> shipOptional = shipRepository.findShipAndPurchaseOrdersByShipNumber(shipDto.getShipNumber());
            if (shipOptional.isEmpty()) {
                throw new Exception("Ship not found");
            }

            Ship ship = shipOptional.get();

            // Check if the ship has the PurchaseOrder with the given PONumber
            boolean hasPurchaseOrder = ship.getPurchaseOrders().stream()
                    .anyMatch(po -> po.getPoNr().equals(shipDto.getPoNr()));

            if (!hasPurchaseOrder) {
                throw new Exception("Purchase Order not found for the given ship");
            }

            // Create DockOperation and associated operations
            DockOperation dockOperation = new DockOperation();
            dockOperation.setShip(ship);
            dockOperation.setArrivalTime(LocalDateTime.now());

            dockOperation.setStatus(Status.IO);

            // Step 1: Schedule Inspection Operation
            InspectionOperation inspectionOperation = new InspectionOperation();
            inspectionOperation.setStartTime(LocalDateTime.now());
            inspectionOperation.setEndTime(LocalDateTime.now().plusMinutes(5));  // Since we want the inspection to be done isntantly and its always positive we set the endTime to plus 1 minute of its start time
            inspectionOperation.setInspectionNumber(generateInspectionNumber());  // Generate inspection number
            inspectionOperationRepository.save(inspectionOperation);
            dockOperation.setInspectionOperation(inspectionOperation);



            BunkerOperation bunkerOperation = new BunkerOperation();

            bunkerOperationRepository.save(bunkerOperation);
            dockOperation.setBunkerOperation(bunkerOperation);

            // Save the dock operation
            dockOperationRepository.save(dockOperation);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Transactional
    public void CompleteLoading(Long dockOperationId) throws Exception {
        Optional<DockOperation> dockOperationOptional = dockOperationRepository.findById(dockOperationId);
        if (dockOperationOptional.isEmpty()) {
            throw new Exception("Dock operation not found");
        }

        DockOperation dockOperation = dockOperationOptional.get();
        // Ensure that the status is in the LOADING state before completing the operation.
        if (dockOperation.getStatus() == Status.LOADING) {
            dockOperation.setStatus(Status.FINISHED);  // Mark the operation as finished
            dockOperation.setDepartureTime(LocalDateTime.now());  // Set departure time
            dockOperationRepository.save(dockOperation);  // Save the updated dock operation
        } else {
            throw new Exception("Cannot complete loading. Dock operation is not in the loading state.");
        }
    }

    @Transactional
    public Optional<DockOperation> getLatestDockOperation(String shipNumber) {
        List<DockOperation> dockOperations = dockOperationRepository.findDockOperationByShip_ShipNumber(shipNumber);

        return dockOperations.stream()
                .max(Comparator.comparing(DockOperation::getArrivalTime));
    }


    // Helper methods

    public DockOperationDto toDTO(DockOperation dockOperation) {
        DockOperationDto dto = new DockOperationDto();
        dto.setShipNumber(dockOperation.getShip().getShipNumber());
        dto.setStatus(dockOperation.getStatus());
        dto.setArrivalTime(dockOperation.getArrivalTime());
        dto.setDepartureTime(dockOperation.getDepartureTime());
        dto.setBunkerOperation(dockOperation.getBunkerOperation());
        dto.setInspectionOperation(dockOperation.getInspectionOperation());
        return dto;
    }



    private String generateInspectionNumber() {
        // Generate a unique inspection number (you can customize this logic)
        return "INS-" + LocalDateTime.now().toString().replace(":", "").replace(".", "");
    }




}
