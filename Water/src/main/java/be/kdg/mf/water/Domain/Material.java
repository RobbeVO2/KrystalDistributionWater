package be.kdg.mf.water.Domain;

import java.util.UUID;

public class Material {

    private UUID materialId;
    private String description;
    private String materialType;
    private double storagePrice; // per ton per dag per dollar
    private double sellingPrice; // per ton per dollar

    public Material(UUID materialId, String description, String materialType, double storagePrice, double sellingPrice) {
        this.materialId = materialId;
        this.description = description;
        this.materialType = materialType;
        this.storagePrice = storagePrice;
        this.sellingPrice = sellingPrice;
    }

    public UUID getMaterialId() {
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
