package be.kdg.mf.water.Domain;

import jakarta.persistence.*;

import java.util.ArrayList;

@Entity
public class Ship {

    @Id
    private String shipNumber;

    @OneToMany(orphanRemoval = true)
    private ArrayList<PurchaseOrder> purchaseOrder;
    @OneToOne
    private DockOperation dockOperation;


    public Ship(String shipNumber, ArrayList<PurchaseOrder> purchaseOrder, DockOperation dockOperation) {
        this.shipNumber = shipNumber;
        this.purchaseOrder = purchaseOrder;
        this.dockOperation = dockOperation;
    }

    public Ship() {

    }

    public String getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(String shipNumber) {
        this.shipNumber = shipNumber;
    }

    public ArrayList<PurchaseOrder> getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(ArrayList<PurchaseOrder> purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public DockOperation getDockOperation() {
        return dockOperation;
    }

    public void setDockOperation(DockOperation dockOperation) {
        this.dockOperation = dockOperation;
    }
}
