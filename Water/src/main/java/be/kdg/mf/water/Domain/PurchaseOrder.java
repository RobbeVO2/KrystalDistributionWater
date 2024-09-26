package be.kdg.mf.water.Domain;

import java.util.ArrayList;
import java.util.UUID;

public class PurchaseOrder {

    private UUID referenceUUID;
    private String poNr;
    private String vesselNr;
    private CustomerParty customerParty;

    private ArrayList<OrderLine> orderLines;

}
