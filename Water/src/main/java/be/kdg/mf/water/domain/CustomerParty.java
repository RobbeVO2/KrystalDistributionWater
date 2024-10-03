package be.kdg.mf.water.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class CustomerParty {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID customerId;
    private String name;
    private String address;

    @OneToMany(orphanRemoval = true)
    private List<PurchaseOrder> purchaseOrders = new ArrayList<>();

    public CustomerParty(UUID customerId, String name, String address, ArrayList<PurchaseOrder> purchaseOrders) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.purchaseOrders = purchaseOrders;
    }

    public CustomerParty() {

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

    public List<PurchaseOrder> getPurchaseOrder() {
        return purchaseOrders;
    }

    public void setPurchaseOrder(ArrayList<PurchaseOrder> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
    }
}
