package be.kdg.mf.water.Domain;

import java.util.ArrayList;
import java.util.UUID;

public class CustomerParty {

    private UUID customerId;
    private String name;
    private String address;

    private ArrayList<PurchaseOrder> purchaseOrder;
}
