package be.kdg.mf.water.Domain;

import java.time.LocalTime;

public class DockOperation {

    private int dockOperationId;
    private LocalTime arrivalTime;
    private LocalTime departureTime;
    private Status status;

    private InspectionOperation inspectionOperation;
    private BunkerOperation bunkerOperation;

}
