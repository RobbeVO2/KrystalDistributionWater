package be.kdg.mf.water.Domain;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class InspectionOperation {
    private long inspectionOperationId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public InspectionOperation(long inspectionOperationId, LocalDateTime startTime, LocalDateTime endTime) {
        this.inspectionOperationId = inspectionOperationId;
        this.startTime = startTime;
        this.endTime = endTime;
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
