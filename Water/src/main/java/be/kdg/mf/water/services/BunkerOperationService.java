package be.kdg.mf.water.services;


import be.kdg.mf.water.config.BunkerOperationsConfig;
import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.Status;
import be.kdg.mf.water.domain.dto.BunkerOperationDto;
import be.kdg.mf.water.exceptions.BunkerOperationNotFoundException;
import be.kdg.mf.water.exceptions.DockOperationNotFoundException;
import be.kdg.mf.water.exceptions.InvalidBunkerOperationsStartTimeException;
import be.kdg.mf.water.exceptions.MaxBunkerOperationsReachedException;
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

        // Retrieve dock operation and bunker operation
        DockOperation latestDockOperation = retrieveLatestDockOperation(bunkerOperationDto.getShipNumber());
        BunkerOperation bunkerOperation = retrieveBunkerOperation(latestDockOperation);

        // Check constraints for scheduling the bunker operation
        validateBunkerOperationSchedule(bunkerOperationDto.getStartTime());

        // Set bunker operation timings and update dock operation
        scheduleBunkerOperation(bunkerOperation, bunkerOperationDto.getStartTime(), latestDockOperation);

        return "Bunker operation successfully scheduled.";
    }


    public List<BunkerOperation> getBunkerOperationsForToday() {
        log.info("Retrieving bunker operations for today");
        LocalDate today = LocalDate.now();


        return bunkerOperationRepository.findByStartTimeDate(today);
    }

    private DockOperation retrieveLatestDockOperation(String shipNumber) {
        List<DockOperation> dockOperations = dockOperationRepository.findDockOperationByShip_ShipNumber(shipNumber);

        if (dockOperations.isEmpty()) {
            log.error("No dock operations found for ship with number: {}", shipNumber);
            throw new DockOperationNotFoundException("No dock operations found for ship with number: " + shipNumber);
        }

        return dockOperations.get(0); // Get the latest dock operation
    }

    private BunkerOperation retrieveBunkerOperation(DockOperation dockOperation) {
        BunkerOperation bunkerOperation = dockOperation.getBunkerOperation();

        if (bunkerOperation == null) {
            log.error("No bunker operation found for dock operation with ship number: {}", dockOperation.getShip().getShipNumber());
            throw new BunkerOperationNotFoundException("No bunker operation found for ship with number: " + dockOperation.getShip().getShipNumber());
        }

        return bunkerOperation;
    }

    private void validateBunkerOperationSchedule(LocalDateTime startTime) {
        // Check the number of scheduled operations for the day
        if (calculateBunkerOperationCountForDay(startTime.toLocalDate()) >= bunkerOperationsConfig.getMaxBunkerOperationsPerDay()) {
            log.error("The maximum number of bunker operations for the day has been reached.");
            throw new MaxBunkerOperationsReachedException("The maximum number of bunker operations for the day has been reached.");
        }

        // Check if the start time is valid (within the allowed time window)
        if (!isValidBunkerOperationStartTime(startTime)) {
            log.error("Invalid start time for bunker operation: {}", startTime);
            throw new InvalidBunkerOperationsStartTimeException("Invalid start time for bunker operation: " + startTime);
        }
    }

    private void scheduleBunkerOperation(BunkerOperation bunkerOperation, LocalDateTime startTime, DockOperation dockOperation) {
        bunkerOperation.setStartTime(startTime);
        bunkerOperation.setEndTime(startTime.plusHours(bunkerOperationsConfig.getBunkerOperationDurationInHours())); // Each Bunker Operation lasts 4 hours
        bunkerOperationRepository.save(bunkerOperation);

        dockOperation.setBunkerOperation(bunkerOperation);
        dockOperation.setStatus(Status.BO);
        dockOperationRepository.save(dockOperation);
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
