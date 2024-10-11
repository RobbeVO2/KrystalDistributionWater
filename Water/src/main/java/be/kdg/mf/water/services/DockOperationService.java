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
            inspectionOperation.setEndTime(LocalDateTime.now().plusHours(1));  // We assume it takes 1 hour to do an inspection operation
            inspectionOperation.setInspectionNumber(generateInspectionNumber());  // Generate inspection number
            inspectionOperationRepository.save(inspectionOperation);
            dockOperation.setInspectionOperation(inspectionOperation);

            dockOperation.setStatus(Status.BO);

            // Step 2: Schedule Bunker Operation if within limits
            LocalDateTime startTime = calculateBunkerOperationStartTime();
            if (startTime == null) {
                // No available slots for bunker operations today
                throw new Exception("Maximum number of bunker operations reached for the day");
            }

            BunkerOperation bunkerOperation = new BunkerOperation();
            bunkerOperation.setStartTime(startTime);
            bunkerOperation.setEndTime(startTime.plusHours(4));  // Each operation lasts 4 hours
            bunkerOperationRepository.save(bunkerOperation);
            dockOperation.setBunkerOperation(bunkerOperation);

            dockOperation.setStatus(Status.LOADING);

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

    private LocalDateTime calculateBunkerOperationStartTime() {
        // Get the number of bunker operations scheduled for today
        LocalDateTime today = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endOfDay = today.plusDays(1).minusNanos(1);

        long bunkerCountToday = bunkerOperationRepository.countByStartTimeBetween(today, endOfDay);
        int maxOperationsPerDay = bunkerOperationsConfig.getMaxBunkerOperationsPerDay();


        if (bunkerCountToday >= maxOperationsPerDay) {
            return null;  // Max number of operations reached
        }

        // Find the latest operation end time and schedule the next one
        LocalDateTime lastOperationEndTime = bunkerOperationRepository.findLastEndTime(today, endOfDay)
                .orElse(today.withHour(8));  // Start from 8 AM if no operations are planned yet

        return lastOperationEndTime.plusHours(4);  // Schedule the next one 4 hours after the last one
    }


}
