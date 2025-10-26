/**
 * Main class to demonstrate inheritance between Circle and Cylinder classes
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Java Inheritance Demo: Circle and Cylinder ===\n");
        
        // Create Circle object
        Circle circle = new Circle(5.0);
        System.out.println("Circle Details:");
        System.out.println(circle.toString());
        System.out.printf("Area: %.2f\n", circle.getArea());
        System.out.printf("Circumference: %.2f\n", circle.getCircumference());
        System.out.println();
        
        // Create Cylinder object
        Cylinder cylinder = new Cylinder(3.0, 7.0);
        System.out.println("Cylinder Details:");
        System.out.println(cylinder.toString());
        System.out.printf("Base Area: %.2f\n", cylinder.getArea()); // Inherited method
        System.out.printf("Volume: %.2f\n", cylinder.getVolume());
        System.out.printf("Surface Area: %.2f\n", cylinder.getSurfaceArea());
        System.out.println();
        
        // Demonstrate polymorphism
        System.out.println("=== Polymorphism Demo ===");
        Circle shape1 = new Circle(4.0);
        Circle shape2 = new Cylinder(2.0, 5.0); // Cylinder object referenced as Circle
        
        System.out.println("Shape 1: " + shape1.toString());
        System.out.printf("Area: %.2f\n", shape1.getArea());
        
        System.out.println("Shape 2: " + shape2.toString());
        System.out.printf("Area: %.2f\n", shape2.getArea());
        
        // Note: We cannot call getVolume() on shape2 because it's referenced as Circle
        // But if we cast it to Cylinder, we can access cylinder-specific methods
        if (shape2 instanceof Cylinder) {
            Cylinder cyl = (Cylinder) shape2;
            System.out.printf("Volume: %.2f\n", cyl.getVolume());
        }
    }
}
