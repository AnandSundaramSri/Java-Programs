/**
 * Circle class - Base class representing a circle
 */
public class Circle {
    // Protected so that subclasses can access directly
    protected double radius;
    
    // Default constructor
    public Circle() {
        this.radius = 1.0;
    }
    
    // Constructor with radius parameter
    public Circle(double radius) {
        this.radius = radius;
    }
    
    // Getter for radius
    public double getRadius() {
        return radius;
    }
    
    // Setter for radius
    public void setRadius(double radius) {
        this.radius = radius;
    }
    
    // Method to calculate area of circle
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    // Method to calculate circumference of circle
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
    
    // toString method for displaying circle information
    @Override
    public String toString() {
        return String.format("Circle[radius=%.2f]", radius);
    }
}
