// Table.java
public class Table implements Furniture {
    private double length;
    private double width;
    private double height;
    
    public Table(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }
    
    public double[] getDimensions() {
        return new double[]{length, width, height};
    }
    
    @Override
    public double accept(ShippingCostVisitor visitor) {
        return visitor.visitTable(this);
    }
}