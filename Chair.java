// Chair.java
public class Chair implements Furniture {
    private double weight;
    private String material;
    
    public Chair(double weight, String material) {
        this.weight = weight;
        this.material = material;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public String getMaterial() {
        return material;
    }
    
    @Override
    public double accept(ShippingCostVisitor visitor) {
        return visitor.visitChair(this);
    }
}