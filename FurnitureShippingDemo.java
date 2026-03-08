// FurnitureShippingDemo.java
import java.util.ArrayList;
import java.util.List;

public class FurnitureShippingDemo {
    public static void main(String[] args) {
        // Create furniture items
        List<Furniture> furnitureList = new ArrayList<>();
        
        furnitureList.add(new Chair(5.5, "Wood"));
        furnitureList.add(new Chair(3.2, "Metal"));
        furnitureList.add(new Table(2.0, 1.5, 0.8));
        furnitureList.add(new Sofa(2.5));
        furnitureList.add(new Sofa(1.8));
        
        // Calculate shipping costs using different visitors
        System.out.println("=== Standard Shipping Calculation ===");
        calculateShipping(furnitureList, new StandardShippingVisitor());
        
        System.out.println("\n=== Express Shipping Calculation ===");
        calculateShipping(furnitureList, new ExpressShippingVisitor());
    }
    
    private static void calculateShipping(List<Furniture> furnitureList, ShippingCostVisitor visitor) {
        for (Furniture furniture : furnitureList) {
            double cost = furniture.accept(visitor);
            
            // Print details based on furniture type
            if (furniture instanceof Chair) {
                Chair chair = (Chair) furniture;
                System.out.printf("Chair (%s, %.1f kg): $%.2f%n", 
                    chair.getMaterial(), chair.getWeight(), cost);
            } else if (furniture instanceof Table) {
                Table table = (Table) furniture;
                double[] dims = table.getDimensions();
                System.out.printf("Table (%.1fx%.1f): $%.2f%n", 
                    dims[0], dims[1], cost);
            } else if (furniture instanceof Sofa) {
                Sofa sofa = (Sofa) furniture;
                System.out.printf("Sofa (volume: %.1f): $%.2f%n", 
                    sofa.getVolume(), cost);
            }
        }
        
        // Display total cost
        if (visitor instanceof StandardShippingVisitor) {
            System.out.printf("Total standard shipping cost: $%.2f%n", 
                ((StandardShippingVisitor) visitor).getTotalCost());
        } else if (visitor instanceof ExpressShippingVisitor) {
            System.out.printf("Total express shipping cost: $%.2f%n", 
                ((ExpressShippingVisitor) visitor).getTotalCost());
        }
    }
}