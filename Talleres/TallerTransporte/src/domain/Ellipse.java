package domain;

import java.util.Locale;

/**
 * Ellipse shape defined by its semi-major axis and semi-minor axis.
 * Enforces positive lengths with semiMajorAxis >= semiMinorAxis.
 */
public class Ellipse extends Shape {

    private double semiMajorAxis;
    private double semiMinorAxis;

    /**
     * Creates an ellipse centered at (x, y) with the given semi-axes.
     *
     * @param id            unique shape identifier
     * @param x             x-coordinate of the center
     * @param y             y-coordinate of the center
     * @param semiMajorAxis semi-major axis length (must be positive and >= semiMinorAxis)
     * @param semiMinorAxis semi-minor axis length (must be positive)
     */
    public Ellipse(String id, double x, double y, double semiMajorAxis, double semiMinorAxis) {
        super(id, x, y);
        validateAxes(semiMajorAxis, semiMinorAxis);
        this.semiMajorAxis = semiMajorAxis;
        this.semiMinorAxis = semiMinorAxis;
    }

    public double getSemiMajorAxis() {
        return semiMajorAxis;
    }

    public void setSemiMajorAxis(double semiMajorAxis) {
        setAxes(semiMajorAxis, this.semiMinorAxis);
    }

    public double getSemiMinorAxis() {
        return semiMinorAxis;
    }

    public void setSemiMinorAxis(double semiMinorAxis) {
        setAxes(this.semiMajorAxis, semiMinorAxis);
    }

    /**
     * Updates both semi-axes atomically after verifying positivity and semiMajorAxis >= semiMinorAxis.
     *
     * @param semiMajorAxis semi-major axis length
     * @param semiMinorAxis semi-minor axis length
     */
    public void setAxes(double semiMajorAxis, double semiMinorAxis) {
        validateAxes(semiMajorAxis, semiMinorAxis);
        this.semiMajorAxis = semiMajorAxis;
        this.semiMinorAxis = semiMinorAxis;
    }

    private static void validateAxes(double semiMajorAxis, double semiMinorAxis) {
        validatePositive(semiMajorAxis, "Semi-major axis");
        validatePositive(semiMinorAxis, "Semi-minor axis");
        if (semiMajorAxis < semiMinorAxis) {
            throw new IllegalArgumentException(
                    "Semi-major axis must be greater than or equal to semi-minor axis.");
        }
    }

    @Override
    public double calculateArea() {
        return Math.PI * semiMajorAxis * semiMinorAxis;
    }

    /**
     * Approximates the ellipse perimeter using Ramanujan's second formula,
     * which matches 2 * pi * r exactly when both semi-axes are equal.
     */
    @Override
    public double calculatePerimeter() {
        double sum = semiMajorAxis + semiMinorAxis;
        double diff = semiMajorAxis - semiMinorAxis;
        double h = (diff * diff) / (sum * sum);
        return Math.PI * sum * (1.0 + (3.0 * h) / (10.0 + Math.sqrt(4.0 - 3.0 * h)));
    }

    @Override
    public String getShapeType() {
        return "Ellipse";
    }

    @Override
    public String getDimensionsDescription() {
        return String.format(Locale.US,
                "semiMajorAxis=%.2f, semiMinorAxis=%.2f",
                semiMajorAxis, semiMinorAxis);
    }
}
