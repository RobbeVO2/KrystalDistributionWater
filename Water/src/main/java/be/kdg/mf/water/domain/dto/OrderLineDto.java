package be.kdg.mf.water.domain.dto;

public class OrderLineDto {

    private String materialType;
    private double quantity;

    public OrderLineDto() {
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}
