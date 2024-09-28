package be.kdg.mf.water.Domain;

import java.util.ArrayList;
import java.util.UUID;

public class PurchaseOrder {

    private UUID referenceUUID;
    private String poNr;
    private String vesselNr;
    private CustomerParty customerParty;

    private ArrayList<OrderLine> orderLines;


    public double CalculateTotalPrice() {
        double totalPrice = 0;
        for (OrderLine orderLine : orderLines) {
            totalPrice += orderLine.getQuantity() * orderLine.getMaterial().getSellingPrice();
        }
        return totalPrice;
    }


    // our commission is 1% of the total price
    public double CalculateCommissionFromTotalPrice() {
        return CalculateTotalPrice() * 0.01;
    }

    public PurchaseOrder(UUID referenceUUID, String poNr, String vesselNr, CustomerParty customerParty, ArrayList<OrderLine> orderLines) {
        this.referenceUUID = referenceUUID;
        this.poNr = poNr;
        this.vesselNr = vesselNr;
        this.customerParty = customerParty;
        this.orderLines = orderLines;
    }

    public UUID getReferenceUUID() {
        return referenceUUID;
    }

    public void setReferenceUUID(UUID referenceUUID) {
        this.referenceUUID = referenceUUID;
    }

    public String getPoNr() {
        return poNr;
    }

    public void setPoNr(String poNr) {
        this.poNr = poNr;
    }

    public String getVesselNr() {
        return vesselNr;
    }

    public void setVesselNr(String vesselNr) {
        this.vesselNr = vesselNr;
    }

    public CustomerParty getCustomerParty() {
        return customerParty;
    }

    public void setCustomerParty(CustomerParty customerParty) {
        this.customerParty = customerParty;
    }

    public ArrayList<OrderLine> getOrderLines() {
        return orderLines;
    }

    public void setOrderLines(ArrayList<OrderLine> orderLines) {
        this.orderLines = orderLines;
    }
}
