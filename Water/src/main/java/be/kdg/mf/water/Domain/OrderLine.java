package be.kdg.mf.water.Domain;

public class OrderLine {
    private long lineNumber;
    private double quantity;
    private Material material;

    public OrderLine(long lineNumber, double quantity, Material material) {
        this.lineNumber = lineNumber;
        this.quantity = quantity;
        this.material = material;
    }

    public long getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }
}
