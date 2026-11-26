package domain;

import java.util.Locale;

/**
 * Circle shape defined by its radius.
 */
public class Circle extends Shape {

    private double radius;

    /**
     * Creates a circle centered at (x, y) with the given radius.
     *
     * @param id     unique shape identifier
     * @param x      x-coordinate of the center
     * @param y      y-coordinate of the center
     * @param radius circle radius (must be positive)
     */
    public Circle(String id, double x, double y, double radius) {
        super(id, x, y);
        this.radius = validatePositive(radius, "Radius");
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = validatePositive(radius, "Radius");
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2.0 * Math.PI * radius;
    }

    @Override
    public String getShapeType() {
        return "Circle";
    }

    @Override
    public String getDimensionsDescription() {
        return String.format(Locale.US, "radius=%.2f", radius);
    }
}
