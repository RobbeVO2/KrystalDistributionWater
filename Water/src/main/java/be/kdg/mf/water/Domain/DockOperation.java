package be.kdg.mf.water.Domain;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class DockOperation {

    private int dockOperationId;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private Status status;

    private InspectionOperation inspectionOperation;
    private BunkerOperation bunkerOperation;

}
