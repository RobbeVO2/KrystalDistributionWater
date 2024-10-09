package be.kdg.mf.water.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID referenceUUID;

    private String poNr;

    @ManyToOne
    private CustomerParty customerParty;

    @ManyToOne
    private SellerParty sellerParty;

    @OneToMany
    private List<OrderLine> orderLines = new ArrayList<>();

    @ManyToOne
    private Ship ship;



    public PurchaseOrder() {

    }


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

    public PurchaseOrder(UUID referenceUUID, String poNr, CustomerParty customerParty, SellerParty sellerParty, ArrayList<OrderLine> orderLines, Ship ship) {
        this.referenceUUID = referenceUUID;
        this.poNr = poNr;
        this.customerParty = customerParty;
        this.orderLines = orderLines;
        this.ship = ship;
        this.sellerParty = sellerParty;
    }

    public PurchaseOrder( String poNr, CustomerParty customerParty, SellerParty sellerParty, ArrayList<OrderLine> orderLines, Ship ship) {
        this.poNr = poNr;
        this.customerParty = customerParty;
        this.orderLines = orderLines;
        this.ship = ship;
        this.sellerParty = sellerParty;
    }



    public SellerParty getSellerParty() {
        return sellerParty;
    }

    public void setSellerParty(SellerParty sellerParty) {
        this.sellerParty = sellerParty;
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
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



    public CustomerParty getCustomerParty() {
        return customerParty;
    }

    public void setCustomerParty(CustomerParty customerParty) {
        this.customerParty = customerParty;
    }

    public List<OrderLine> getOrderLines() {
        return orderLines;
    }

    public void setOrderLines(ArrayList<OrderLine> orderLines) {
        this.orderLines = orderLines;
    }

    public void setOrderLines(List<OrderLine> orderLines) {
        this.orderLines = orderLines;
    }
}
