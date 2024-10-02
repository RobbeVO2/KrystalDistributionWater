package be.kdg.mf.water.Domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalTime;

@Entity
public class BunkerOperation {

    // er mogen maar 6 bunker operaties gedaan worden per dag
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long bunkerOperationId;
    private LocalTime startTime;
    private LocalTime EndTime;

    public BunkerOperation(long bunkerOperationId, LocalTime startTime, LocalTime endTime) {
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

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return EndTime;
    }

    public void setEndTime(LocalTime endTime) {
        EndTime = endTime;
    }
}
