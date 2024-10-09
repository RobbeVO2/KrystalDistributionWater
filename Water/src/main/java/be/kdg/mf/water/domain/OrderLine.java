package be.kdg.mf.water.domain;

import jakarta.persistence.*;

@Entity
public class OrderLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long lineNumber;
    private double quantity;

    @ManyToOne
    private Material material;

    public OrderLine(long lineNumber, double quantity, Material material) {
        this.lineNumber = lineNumber;
        this.quantity = quantity;
        this.material = material;
    }

    public OrderLine() {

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
