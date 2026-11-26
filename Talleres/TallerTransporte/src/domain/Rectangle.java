package domain;

import java.util.Locale;

/**
 * Rectangle shape defined by its width and height.
 */
public class Rectangle extends Shape {

    private double width;
    private double height;

    /**
     * Creates a rectangle centered at (x, y) with the given width and height.
     *
     * @param id     unique shape identifier
     * @param x      x-coordinate of the center
     * @param y      y-coordinate of the center
     * @param width  rectangle width (must be positive)
     * @param height rectangle height (must be positive)
     */
    public Rectangle(String id, double x, double y, double width, double height) {
        super(id, x, y);
        this.width = validatePositive(width, "Width");
        this.height = validatePositive(height, "Height");
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = validatePositive(width, "Width");
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = validatePositive(height, "Height");
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2.0 * (width + height);
    }

    @Override
    public String getShapeType() {
        return "Rectangle";
    }

    @Override
    public String getDimensionsDescription() {
        return String.format(Locale.US, "width=%.2f, height=%.2f", width, height);
    }
}
