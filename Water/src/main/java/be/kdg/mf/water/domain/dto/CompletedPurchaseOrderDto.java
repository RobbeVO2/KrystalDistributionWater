package be.kdg.mf.water.domain.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class CompletedPurchaseOrderDto {
    private UUID id;
    private String poNr;
    private LocalDateTime completionTime;

    public CompletedPurchaseOrderDto() {
    }

    public CompletedPurchaseOrderDto(UUID id, String poNr, LocalDateTime completionTime) {
        this.id = id;
        this.poNr = poNr;
        this.completionTime = completionTime;
    }

    public CompletedPurchaseOrderDto(UUID id, String poNr) {
        this.id = id;
        this.poNr = poNr;
    }
}
