package be.kdg.mf.water.Domain;

import jakarta.persistence.*;

import java.util.Set;
import java.util.UUID;

@Entity
public class SellerParty {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID sellerId;
    private String name;
    private String address;

    @OneToMany(orphanRemoval = true)
    private Set<PurchaseOrder> purchaseOrders;


    public SellerParty(UUID sellerId, String name, String address, Set<PurchaseOrder> purchaseOrders) {
        this.sellerId = sellerId;
        this.name = name;
        this.address = address;
        this.purchaseOrders = purchaseOrders;
    }


    public SellerParty() {

    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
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

    public Set<PurchaseOrder> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(Set<PurchaseOrder> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
    }
}
