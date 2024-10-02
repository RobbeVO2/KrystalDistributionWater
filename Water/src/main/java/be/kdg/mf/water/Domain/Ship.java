package be.kdg.mf.water.Domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class Ship {

    @Id
    private String shipNumber;

    @OneToMany(orphanRemoval = true)
    private Set<PurchaseOrder> purchaseOrders = new HashSet<>();
    @OneToMany(orphanRemoval = true)
    private Set<DockOperation> dockOperations;


    public Ship(String shipNumber, HashSet<PurchaseOrder> purchaseOrders, HashSet<DockOperation> dockOperations) {
        this.shipNumber = shipNumber;
        this.purchaseOrders = purchaseOrders;
        this.dockOperations = dockOperations;
    }

    public Ship() {

    }



    public String getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(String shipNumber) {
        this.shipNumber = shipNumber;
    }

    public Set<PurchaseOrder> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(HashSet<PurchaseOrder> purchaseOrder) {
        this.purchaseOrders = purchaseOrder;
    }

    public Set<DockOperation> getDockOperations() {
        return dockOperations;
    }

    public void setDockOperations(Set<DockOperation> dockOperation) {
        this.dockOperations = dockOperation;
    }
}
