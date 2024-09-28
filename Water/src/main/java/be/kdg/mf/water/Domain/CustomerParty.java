package be.kdg.mf.water.Domain;

import java.util.ArrayList;
import java.util.UUID;

public class CustomerParty {

    private UUID customerId;
    private String name;
    private String address;

    private ArrayList<PurchaseOrder> purchaseOrder;

    public CustomerParty(UUID customerId, String name, String address, ArrayList<PurchaseOrder> purchaseOrder) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.purchaseOrder = purchaseOrder;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public ArrayList<PurchaseOrder> getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(ArrayList<PurchaseOrder> purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }
}
