package be.kdg.mf.water.domain.dto;

import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.PurchaseOrder;
import jakarta.persistence.OneToMany;

import java.util.HashSet;
import java.util.Set;

public class ShipDto {

    private String shipNumber;

    private String purchaseOrderNumber;


}
