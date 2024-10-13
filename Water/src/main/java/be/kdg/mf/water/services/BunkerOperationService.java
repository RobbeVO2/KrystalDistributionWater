package be.kdg.mf.water.services;


import be.kdg.mf.water.config.BunkerOperationsConfig;
import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.Status;
import be.kdg.mf.water.domain.dto.BunkerOperationDto;
import be.kdg.mf.water.repositorys.BunkerOperationRepository;
import be.kdg.mf.water.repositorys.DockOperationRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Slf4j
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
        log.info("Scheduling bunker operation for ship with number: {}", bunkerOperationDto.getShipNumber());

        String shipNumber = bunkerOperationDto.getShipNumber();
        LocalDateTime startTime = bunkerOperationDto.getStartTime();

        // Retrieve all dock operations for the given ship, including associated Inspection and Bunker operations
        List<DockOperation> dockOperations = dockOperationRepository.findDockOperationByShip_ShipNumber(shipNumber);

        if (dockOperations.isEmpty()) {
            log.error("No dock operations found for ship with number: {}", shipNumber);
            throw new IllegalArgumentException("No dock operations found for ship with number: " + shipNumber);
        }

        // Get the latest dock operation (first in the list)
        DockOperation latestDockOperation = dockOperations.get(0);

        BunkerOperation bunkerOperation = latestDockOperation.getBunkerOperation();
        if (bunkerOperation == null) {
            log.error("No bunker operation found for ship with number: {}", shipNumber);
            throw new IllegalArgumentException("No bunker operation found for ship with number: " + shipNumber);
        }


        // Check if the number of scheduled operations for the day has been reached

        var amountOfBunkerOperations = calculateBunkerOperationCountForDay(startTime.toLocalDate());

        if (amountOfBunkerOperations >= bunkerOperationsConfig.getMaxBunkerOperationsPerDay()) {
            log.error("The maximum number of bunker operations for the day has been reached.");
            throw new IllegalArgumentException("The maximum number of bunker operations for the day has been reached.");
        }

        // Verify that the desired startTime is within the allowed window (between 12 AM and 12 PM)
        if (!isValidBunkerOperationStartTime(startTime)) {
            log.error("Invalid start time for bunker operation: {}", startTime);
            throw new IllegalArgumentException("Invalid start time for bunker operation: " + startTime);
        }

        // Create and save the BunkerOperation
        bunkerOperation.setStartTime(startTime);
        bunkerOperation.setEndTime(startTime.plusHours(bunkerOperationsConfig.getBunkerOperationDurationInHours()));  // Each Bunker Operation lasts 4 hours
        bunkerOperationRepository.save(bunkerOperation);

        // Associate the BunkerOperation with the latest DockOperation
        latestDockOperation.setBunkerOperation(bunkerOperation);
        latestDockOperation.setStatus(Status.BO);
        dockOperationRepository.save(latestDockOperation);  // Save the updated DockOperation

        return "Bunker operation successfully scheduled.";
    }

    @Transactional
    public List<BunkerOperation> getBunkerOperationsForToday() {
        log.info("Retrieving bunker operations for today");
        LocalDate today = LocalDate.now();


        return bunkerOperationRepository.findByStartTimeDate(today);
    }


    // Helper method to calculate the next available Bunker Operation time

    // Helper to check if the startTime is within 12 AM to 12 PM
    private boolean isValidBunkerOperationStartTime(LocalDateTime startTime) {
        log.info("Checking if the start time for the bunker operation is within the allowed window: {}", startTime);
        // Extract the date and time from the provided start time
        LocalDate operationDate = startTime.toLocalDate();
        LocalTime operationTime = startTime.toLocalTime();

        // Get today's date for comparison
        LocalDate today = LocalDate.now();

        int duration = bunkerOperationsConfig.getBunkerOperationDurationInHours();
        int latestAllowedHour = 24 - duration;


        LocalTime latestAllowedStartTime = LocalTime.of(latestAllowedHour, 0); // 8:00 PM

        // Check if the operation date matches today's date and the time is before the cutoff
        return operationDate.equals(today) && !operationTime.isAfter(latestAllowedStartTime);
    }


    private long calculateBunkerOperationCountForDay(LocalDate day) {
        log.info("Calculating the number of bunker operations for the day: {}", day);
        LocalDateTime startOfDay = day.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);  // End of the day (11:59:59.999)

        // Query the number of bunker operations planned between the start and end of the day
        return bunkerOperationRepository.countByStartTimeBetween(startOfDay, endOfDay);
    }



}
