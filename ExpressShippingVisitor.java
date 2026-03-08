// ExpressShippingVisitor.java
public class ExpressShippingVisitor implements ShippingCostVisitor {
    private double totalCost = 0;
    
    @Override
    public double visitChair(Chair chair) {
        // Express rate for chairs: 50% premium
        double cost = (10 + (chair.getWeight() * 2)) * 1.5;
        totalCost += cost;
        return cost;
    }
    
    @Override
    public double visitTable(Table table) {
        // Express rate for tables: 75% premium
        double[] dims = table.getDimensions();
        double area = dims[0] * dims[1];
        double cost = (20 + (area * 0.5)) * 1.75;
        totalCost += cost;
        return cost;
    }
    
    @Override
    public double visitSofa(Sofa sofa) {
        // Express rate for sofas: 100% premium
        double cost = (50 + (sofa.getVolume() * 10)) * 2;
        totalCost += cost;
        return cost;
    }
    
    public double getTotalCost() {
        return totalCost;
    }
}