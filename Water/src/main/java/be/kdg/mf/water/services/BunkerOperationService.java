package be.kdg.mf.water.services;


import be.kdg.mf.water.config.BunkerOperationsConfig;
import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.Status;
import be.kdg.mf.water.domain.dto.BunkerOperationDto;
import be.kdg.mf.water.repositorys.BunkerOperationRepository;
import be.kdg.mf.water.repositorys.DockOperationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;


@Service
public class BunkerOperationService {

    private final DockOperationRepository dockOperationRepository;
    private final BunkerOperationRepository bunkerOperationRepository;
    private final BunkerOperationsConfig bunkerOperationsConfig;


    public BunkerOperationService(DockOperationRepository dockOperationRepository, BunkerOperationRepository bunkerOperationRepository, BunkerOperationsConfig bunkerOperationsConfig) {
        this.dockOperationRepository = dockOperationRepository;
        this.bunkerOperationRepository = bunkerOperationRepository;
        this.bunkerOperationsConfig = bunkerOperationsConfig;
    }


    @Transactional
    public String scheduleBunkerOperationForShip(BunkerOperationDto bunkerOperationDto) {

        String shipNumber = bunkerOperationDto.getShipNumber();
        LocalDateTime startTime = bunkerOperationDto.getStartTime();

        // Retrieve all dock operations for the given ship, including associated Inspection and Bunker operations
        List<DockOperation> dockOperations = dockOperationRepository.findDockOperationByShip_ShipNumber(shipNumber);

        if (dockOperations.isEmpty()) {
            return "No dock operations found for the ship.";
        }

        // Get the latest dock operation (first in the list)
        DockOperation latestDockOperation = dockOperations.get(0);

        BunkerOperation bunkerOperation = latestDockOperation.getBunkerOperation();
        if (bunkerOperation == null) {
            return "No existing Bunker operation initialized for this dock operation.";
        }

        // Verify that the desired startTime is within the allowed window (between 12 AM and 12 PM)
        if (!isValidBunkerOperationStartTime(startTime)) {
            return "Invalid start time. Bunker operations can only be scheduled between 12 AM and 12 PM.";
        }

        // Check if the number of scheduled operations for the day has been reached

        var amountOfBunkerOperations = calculateBunkerOperationCountForDay(startTime.toLocalDate());

        if (amountOfBunkerOperations >= bunkerOperationsConfig.getMaxBunkerOperationsPerDay()) {
            return "Maximum number of bunker operations reached for this day.";
        }

        // Create and save the BunkerOperation
        bunkerOperation.setStartTime(startTime);
        bunkerOperation.setEndTime(startTime.plusHours(4));  // Each Bunker Operation lasts 4 hours
        bunkerOperationRepository.save(bunkerOperation);

        // Associate the BunkerOperation with the latest DockOperation
        latestDockOperation.setBunkerOperation(bunkerOperation);
        latestDockOperation.setStatus(Status.BO);
        dockOperationRepository.save(latestDockOperation);  // Save the updated DockOperation

        return "Bunker operation successfully scheduled.";
    }

    @Transactional
    public List<BunkerOperation> getBunkerOperationsForToday() {
        LocalDateTime todayStart = LocalDate.now().atStartOfDay();  // 12:00 AM today
        LocalDateTime todayEnd = todayStart.plusDays(1).minusNanos(1);  // 11:59:59 PM today

        // Query to find all bunker operations within today's time range
        return bunkerOperationRepository.findByStartTimeBetween(todayStart, todayEnd);
    }


    // Helper method to calculate the next available Bunker Operation time

    // Helper to check if the startTime is within 12 AM to 12 PM
    private boolean isValidBunkerOperationStartTime(LocalDateTime startTime) {
        // Extract the date and time from the provided start time
        LocalDate operationDate = startTime.toLocalDate();
        LocalTime operationTime = startTime.toLocalTime();

        // Get today's date for comparison
        LocalDate today = LocalDate.now();

        // Define the cutoff time for the last possible bunker operation (8:00 PM)
        LocalTime latestAllowedStartTime = LocalTime.of(20, 0); // 8:00 PM

        // Check if the operation date matches today's date and the time is before the cutoff
        return operationDate.equals(today) && !operationTime.isAfter(latestAllowedStartTime);
    }


    private long calculateBunkerOperationCountForDay(LocalDate day) {
        // Define the start and end of the given day (full 24-hour window)
        LocalDateTime startOfDay = day.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);  // End of the day (11:59:59.999)

        // Query the number of bunker operations planned between the start and end of the day
        return bunkerOperationRepository.countByStartTimeBetween(startOfDay, endOfDay);
    }



}
