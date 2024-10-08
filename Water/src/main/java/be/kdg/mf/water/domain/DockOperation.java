package be.kdg.mf.water.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class DockOperation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long dockOperationId;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private Status status;

    @OneToOne
    private InspectionOperation inspectionOperation;
    @OneToOne
    private BunkerOperation bunkerOperation;

    @ManyToOne
    private Ship ship;


    public DockOperation(long dockOperationId, LocalDateTime arrivalTime, LocalDateTime departureTime, Status status, InspectionOperation inspectionOperation, BunkerOperation bunkerOperation , Ship ship) {
        this.dockOperationId = dockOperationId;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.status = status;
        this.inspectionOperation = inspectionOperation;
        this.bunkerOperation = bunkerOperation;
        this.ship = ship;
    }

    public DockOperation() {

    }

    public void setDockOperationId(long dockOperationId) {
        this.dockOperationId = dockOperationId;
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }

    public long getDockOperationId() {
        return dockOperationId;
    }

    public void setDockOperationId(int dockOperationId) {
        this.dockOperationId = dockOperationId;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public InspectionOperation getInspectionOperation() {
        return inspectionOperation;
    }

    public void setInspectionOperation(InspectionOperation inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }

    public BunkerOperation getBunkerOperation() {
        return bunkerOperation;
    }

    public void setBunkerOperation(BunkerOperation bunkerOperation) {
        this.bunkerOperation = bunkerOperation;
    }
}
