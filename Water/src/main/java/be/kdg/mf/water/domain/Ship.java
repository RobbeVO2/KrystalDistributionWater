package be.kdg.mf.water.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

@Entity
public class Ship {

    @Id
    private String shipNumber;

    @OneToMany(orphanRemoval = true)
    private List<PurchaseOrder> purchaseOrders = new LinkedList<>();
    @OneToMany(orphanRemoval = true)
    private Set<DockOperation> dockOperations;


    public Ship(String shipNumber, LinkedList<PurchaseOrder> purchaseOrders, HashSet<DockOperation> dockOperations) {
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

    public List<PurchaseOrder> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(LinkedList<PurchaseOrder> purchaseOrder) {
        this.purchaseOrders = purchaseOrder;
    }

    public Set<DockOperation> getDockOperations() {
        return dockOperations;
    }

    public void setDockOperations(Set<DockOperation> dockOperation) {
        this.dockOperations = dockOperation;
    }
}
