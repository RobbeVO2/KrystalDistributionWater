package be.kdg.mf.water.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class BunkerOperation {

    // er mogen maar 6 bunker operaties gedaan worden per dag
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long bunkerOperationId;
    private LocalDateTime startTime;
    private LocalDateTime EndTime;

    public BunkerOperation(long bunkerOperationId, LocalDateTime startTime, LocalDateTime endTime) {
        this.bunkerOperationId = bunkerOperationId;
        this.startTime = startTime;
        EndTime = endTime;
    }

    public BunkerOperation() {

    }



    public long getBunkerOperationId() {
        return bunkerOperationId;
    }

    public void setBunkerOperationId(int bunkerOperationId) {
        this.bunkerOperationId = bunkerOperationId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return EndTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        EndTime = endTime;
    }
}
