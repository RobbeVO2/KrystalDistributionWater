package be.kdg.mf.water.Domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long materialId;
    private String description;
    private String materialType;
    private double storagePrice; // per ton per dag per dollar
    private double sellingPrice; // per ton per dollar

    public Material(long materialId, String description, String materialType, double storagePrice, double sellingPrice) {
        this.materialId = materialId;
        this.description = description;
        this.materialType = materialType;
        this.storagePrice = storagePrice;
        this.sellingPrice = sellingPrice;
    }

    public Material() {

    }

    public long getMaterialId() {
        return materialId;
    }


    public String getDescription() {
        return description;
    }


    public String getMaterialType() {
        return materialType;
    }

    public double getStoragePrice() {
        return storagePrice;
    }


    public double getSellingPrice() {
        return sellingPrice;
    }


}
