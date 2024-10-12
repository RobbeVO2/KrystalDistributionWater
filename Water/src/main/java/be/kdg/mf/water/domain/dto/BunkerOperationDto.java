package be.kdg.mf.water.domain.dto;

import java.time.LocalDateTime;

public class BunkerOperationDto {

    private String shipNumber;
    private LocalDateTime startTime;


    public String getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(String shipNumber) {
        this.shipNumber = shipNumber;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
}
