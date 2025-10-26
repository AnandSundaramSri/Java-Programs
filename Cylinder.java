/**
 * Cylinder class - Extends Circle class to represent a cylinder
 */
public class Cylinder extends Circle {
    // Additional property specific to cylinder
    private double height;
    
    // Default constructor
    public Cylinder() {
        super(); // Call parent constructor
        this.height = 1.0;
    }
    
    // Constructor with radius and height parameters
    public Cylinder(double radius, double height) {
        super(radius); // Call parent constructor with radius
        this.height = height;
    }
    
    // Getter for height
    public double getHeight() {
        return height;
    }
    
    // Setter for height
    public void setHeight(double height) {
        this.height = height;
    }
    
    // Method to calculate volume of cylinder
    public double getVolume() {
        return getArea() * height; // Using inherited getArea() method
    }
    
    // Method to calculate surface area of cylinder
    public double getSurfaceArea() {
        return 2 * getArea() + getCircumference() * height;
    }
    
    // Override toString method to include cylinder information
    @Override
    public String toString() {
        return String.format("Cylinder[radius=%.2f, height=%.2f]", radius, height);
    }
}
