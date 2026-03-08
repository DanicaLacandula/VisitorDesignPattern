// StandardShippingVisitor.java
public class StandardShippingVisitor implements ShippingCostVisitor {
    private double totalCost = 0;
    
    @Override
    public double visitChair(Chair chair) {
        // Flat rate for chairs: $10 + $2 per kg
        double cost = 10 + (chair.getWeight() * 2);
        totalCost += cost;
        return cost;
    }
    
    @Override
    public double visitTable(Table table) {
        // Tables: based on surface area
        double[] dims = table.getDimensions();
        double area = dims[0] * dims[1];
        double cost = 20 + (area * 0.5);
        totalCost += cost;
        return cost;
    }
    
    @Override
    public double visitSofa(Sofa sofa) {
        // Sofas: based on volume
        double cost = 50 + (sofa.getVolume() * 10);
        totalCost += cost;
        return cost;
    }
    
    public double getTotalCost() {
        return totalCost;
    }
}