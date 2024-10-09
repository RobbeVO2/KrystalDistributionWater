package be.kdg.mf.water.domain.dto;

import be.kdg.mf.water.domain.CustomerParty;
import be.kdg.mf.water.domain.PurchaseOrder;

import java.util.List;
public class PurchaseOrderDto {

    private String poNr;

    private String customerPartyName;
    private String customerPartyAddress;

    private String sellerPartyName;

    private String sellerPartyAddress;

    private String shipNumber;

    private List<OrderLineDto> orderLines;

    public PurchaseOrderDto() {
    }
    public String getPoNr() {
        return poNr;
    }

    public void setPoNr(String poNr) {
        this.poNr = poNr;
    }

    public String getCustomerPartyName() {
        return customerPartyName;
    }

    public void setCustomerPartyName(String customerPartyName) {
        this.customerPartyName = customerPartyName;
    }

    public String getCustomerPartyAddress() {
        return customerPartyAddress;
    }

    public void setCustomerPartyAddress(String customerPartyAddress) {
        this.customerPartyAddress = customerPartyAddress;
    }

    public String getSellerPartyName() {
        return sellerPartyName;
    }

    public void setSellerPartyName(String sellerPartyName) {
        this.sellerPartyName = sellerPartyName;
    }

    public String getSellerPartyAddress() {
        return sellerPartyAddress;
    }

    public void setSellerPartyAddress(String sellerPartyAddress) {
        this.sellerPartyAddress = sellerPartyAddress;
    }

    public String getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(String shipNumber) {
        this.shipNumber = shipNumber;
    }

    public List<OrderLineDto> getOrderLines() {
        return orderLines;
    }

    public void setOrderLines(List<OrderLineDto> orderLines) {
        this.orderLines = orderLines;
    }


}
