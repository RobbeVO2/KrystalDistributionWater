package be.kdg.mf.water.services;

import be.kdg.mf.water.config.BunkerOperationsConfig;
import be.kdg.mf.water.domain.*;
import be.kdg.mf.water.domain.dto.DockOperationDto;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.exceptions.*;
import be.kdg.mf.water.repositorys.BunkerOperationRepository;
import be.kdg.mf.water.repositorys.DockOperationRepository;
import be.kdg.mf.water.repositorys.InspectionOperationRepository;
import be.kdg.mf.water.repositorys.ShipRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Slf4j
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
    public boolean RegisterShipAndPOAndInitializeDockOperation(ShipDto shipDto) {

        try {

        // Retrieve the ship
        Ship ship = retrieveShip(shipDto.getShipNumber());

        // Check if the ship has the PurchaseOrder with the given PONumber
        validatePurchaseOrder(ship, shipDto.getPoNr());

        // Initialize DockOperation
        DockOperation dockOperation = createDockOperation(ship);

        // Schedule InspectionOperation
        InspectionOperation inspectionOperation = createInspectionOperation();
        dockOperation.setInspectionOperation(inspectionOperation);
        dockOperation.setStatus(Status.IO);

        // Initialize BunkerOperation (without full details)
        BunkerOperation bunkerOperation = new BunkerOperation();
        bunkerOperationRepository.save(bunkerOperation);
        dockOperation.setBunkerOperation(bunkerOperation);

        // Save the dock operation
        dockOperationRepository.save(dockOperation);
        log.info("Dock operation has been saved successfully for ship: {}", shipDto.getShipNumber());

        return true;

        }
        catch ( ShipNotFoundException | PurchaseOrderNotFoundException | DockOperationNotFoundException e) {
            log.error("Error adding purchase order: {}", e.getMessage());
            throw e;
        }

    }


    public void StartLoading(Long dockOperationId) {

        Optional<DockOperation> dockOperationOptional = dockOperationRepository.findById(dockOperationId);

        if (dockOperationOptional.isEmpty()) {
            log.error("Dock operation not found with id: {}", dockOperationId);
            throw new IllegalArgumentException("Dock operation not found with id: " + dockOperationId);
        }

        DockOperation dockOperation = dockOperationOptional.get();

        if (dockOperation.getStatus() == Status.BO) {
            dockOperation.setStatus(Status.LOADING);
            dockOperationRepository.save(dockOperation);
            log.info("The loading for the Dock operation has been marked as in progress");
        } else {
            log.error("Dock operation is not in the Bunker Operation state");
            throw new DockOperationNotFoundException("Dock operation is not in the INSPECTION state");
        }
    }

    @Transactional
    public DockOperation completeLoading(Long dockOperationId) throws Exception {

        Optional<DockOperation> dockOperationOptional = dockOperationRepository.findById(dockOperationId);
        if (dockOperationOptional.isEmpty()) {
            log.error("Dock operation not found with id: {}", dockOperationId);
            throw new Exception("Dock operation not found with id: " + dockOperationId);
        }

        DockOperation dockOperation = dockOperationOptional.get();
        // Ensure that the status is in the LOADING state before completing the operation.
        if (dockOperation.getStatus() == Status.LOADING) {
            dockOperation.setStatus(Status.FINISHED);  // Mark the operation as finished
            dockOperation.setDepartureTime(LocalDateTime.now());  // Set departure time
            var result = dockOperationRepository.save(dockOperation);  // Save the updated dock operation
            log.info("Dock operation has been marked as finished");
            return result;
        } else {
            log.error("Dock operation is not in the LOADING state");
            throw new Exception("Dock operation is not in the LOADING state");
        }
    }

    public Optional<DockOperation> getLatestDockOperation(String shipNumber) {
        List<DockOperation> dockOperations = dockOperationRepository.findDockOperationByShip_ShipNumber(shipNumber);

        return dockOperations.stream()
                .max(Comparator.comparing(DockOperation::getArrivalTime));
    }


    // Helper methods

    private Ship retrieveShip(String shipNumber) {
        log.info("Retrieving ship with number: {}", shipNumber);
        Optional<Ship> shipOptional = shipRepository.findShipAndPurchaseOrdersByShipNumber(shipNumber);

        if (shipOptional.isEmpty()) {
            log.error("Ship not found with number: {}", shipNumber);
            throw new ShipNotFoundException("Ship not found with number: " + shipNumber);
        }
        return shipOptional.get();
    }

    private void validatePurchaseOrder(Ship ship, String poNr) {
        log.info("Checking if the ship contains Purchase Order: {}", poNr);
        boolean hasPurchaseOrder = ship.getPurchaseOrders().stream()
                .anyMatch(po -> po.getPoNr().equals(poNr));

        if (!hasPurchaseOrder) {
            log.error("Purchase order not found with number: {}", poNr);
            throw new PurchaseOrderNotFoundException("Purchase order not found with number: " + poNr);
        }
    }

    private DockOperation createDockOperation(Ship ship) {
        log.info("Creating dock operation for ship: {}", ship.getShipNumber());
        DockOperation dockOperation = new DockOperation();
        dockOperation.setShip(ship);
        dockOperation.setArrivalTime(LocalDateTime.now());
        return dockOperation;
    }

    private InspectionOperation createInspectionOperation() {
        log.info("Scheduling inspection operation");
        InspectionOperation inspectionOperation = new InspectionOperation();
        inspectionOperation.setStartTime(LocalDateTime.now());
        inspectionOperation.setEndTime(LocalDateTime.now().plusMinutes(5)); // Set endTime after 5 minutes
        inspectionOperation.setInspectionNumber(generateInspectionNumber());
        inspectionOperationRepository.save(inspectionOperation);
        log.info("Inspection operation scheduled");
        return inspectionOperation;
    }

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
