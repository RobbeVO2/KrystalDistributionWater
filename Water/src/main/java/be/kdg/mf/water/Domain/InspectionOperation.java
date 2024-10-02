package be.kdg.mf.water.Domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class InspectionOperation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long inspectionOperationId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public InspectionOperation(long inspectionOperationId, LocalDateTime startTime, LocalDateTime endTime) {
        this.inspectionOperationId = inspectionOperationId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public InspectionOperation() {

    }

    public long getInspectionOperationId() {
        return inspectionOperationId;
    }

    public void setInspectionOperationId(int inspectionOperationId) {
        this.inspectionOperationId = inspectionOperationId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
}
