package domain;

import java.util.Locale;

/**
 * Abstract base class representing a planar geometric shape positioned by its center (x, y)
 * and identified by a unique non-blank id.
 */
public abstract class Shape {

    private String id;
    private double x;
    private double y;

    /**
     * Initializes common shape attributes after validating their values.
     *
     * @param id unique non-blank shape identifier
     * @param x  x-coordinate of the shape center
     * @param y  y-coordinate of the shape center
     */
    protected Shape(String id, double x, double y) {
        this.id = validateId(id);
        this.x = validateFinite(x, "X coordinate");
        this.y = validateFinite(y, "Y coordinate");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = validateId(id);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = validateFinite(x, "X coordinate");
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = validateFinite(y, "Y coordinate");
    }

    /**
     * Validates that a numeric dimension is finite and strictly positive.
     *
     * @param value     value to validate
     * @param fieldName descriptive field name for exception messages
     * @return the validated value
     */
    protected static double validatePositive(double value, String fieldName) {
        if (!Double.isFinite(value) || value <= 0.0) {
            throw new IllegalArgumentException(fieldName + " must be a finite positive number.");
        }
        return value;
    }

    private static String validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Shape id must not be null or blank.");
        }
        return id.trim();
    }

    private static double validateFinite(double value, String fieldName) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(fieldName + " must be a finite number.");
        }
        return value;
    }

    /**
     * Calculates the area of this shape.
     *
     * @return area of the shape
     */
    public abstract double calculateArea();

    /**
     * Calculates the perimeter of this shape.
     *
     * @return perimeter of the shape
     */
    public abstract double calculatePerimeter();

    /**
     * Returns the display name of the concrete shape type.
     *
     * @return shape type name
     */
    public abstract String getShapeType();

    /**
     * Returns a formatted summary of the shape's specific dimensions.
     *
     * @return dimensions description
     */
    public abstract String getDimensionsDescription();

    @Override
    public String toString() {
        return String.format(Locale.US,
                "%s[id=%s, center=(%.2f, %.2f), %s, area=%.4f, perimeter=%.4f]",
                getShapeType(), id, x, y, getDimensionsDescription(),
                calculateArea(), calculatePerimeter());
    }
}
