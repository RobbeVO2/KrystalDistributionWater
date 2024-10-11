package be.kdg.mf.water.domain.dto;

import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.domain.Status;

import java.time.LocalDateTime;

public class DockOperationDto {

    private String shipNumber;
    private Status status;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private BunkerOperation bunkerOperation;
    private InspectionOperation inspectionOperation;

    public String getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(String shipNumber) {
        this.shipNumber = shipNumber;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public BunkerOperation getBunkerOperation() {
        return bunkerOperation;
    }

    public void setBunkerOperation(BunkerOperation bunkerOperation) {
        this.bunkerOperation = bunkerOperation;
    }

    public InspectionOperation getInspectionOperation() {
        return inspectionOperation;
    }

    public void setInspectionOperation(InspectionOperation inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }
}
