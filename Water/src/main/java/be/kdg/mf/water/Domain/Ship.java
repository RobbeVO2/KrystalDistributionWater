package be.kdg.mf.water.Domain;

import java.util.ArrayList;

public class Ship {

    private String shipNumber;
    private ArrayList<PurchaseOrder> purchaseOrder;
    private DockOperation dockOperation;


    public Ship(String shipNumber, ArrayList<PurchaseOrder> purchaseOrder, DockOperation dockOperation) {
        this.shipNumber = shipNumber;
        this.purchaseOrder = purchaseOrder;
        this.dockOperation = dockOperation;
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
