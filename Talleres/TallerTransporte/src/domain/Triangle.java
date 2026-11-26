package domain;

import java.util.Locale;

/**
 * Triangle shape defined by the lengths of its three sides.
 * Enforces positive lengths and the triangle inequality invariant.
 */
public class Triangle extends Shape {

    private double sideA;
    private double sideB;
    private double sideC;

    /**
     * Creates a triangle centered at (x, y) with the given three side lengths.
     *
     * @param id    unique shape identifier
     * @param x     x-coordinate of the center
     * @param y     y-coordinate of the center
     * @param sideA length of first side (must be positive)
     * @param sideB length of second side (must be positive)
     * @param sideC length of third side (must be positive)
     */
    public Triangle(String id, double x, double y, double sideA, double sideB, double sideC) {
        super(id, x, y);
        validateTriangle(sideA, sideB, sideC);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    public double getSideA() {
        return sideA;
    }

    public void setSideA(double sideA) {
        setSides(sideA, this.sideB, this.sideC);
    }

    public double getSideB() {
        return sideB;
    }

    public void setSideB(double sideB) {
        setSides(this.sideA, sideB, this.sideC);
    }

    public double getSideC() {
        return sideC;
    }

    public void setSideC(double sideC) {
        setSides(this.sideA, this.sideB, sideC);
    }

    /**
     * Updates all three sides atomically after verifying positivity and the triangle inequality.
     *
     * @param sideA length of first side
     * @param sideB length of second side
     * @param sideC length of third side
     */
    public void setSides(double sideA, double sideB, double sideC) {
        validateTriangle(sideA, sideB, sideC);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    private static void validateTriangle(double sideA, double sideB, double sideC) {
        validatePositive(sideA, "Side A");
        validatePositive(sideB, "Side B");
        validatePositive(sideC, "Side C");
        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA) {
            throw new IllegalArgumentException(
                    "Triangle sides must satisfy the triangle inequality (sum of any two sides must exceed the third).");
        }
    }

    @Override
    public double calculateArea() {
        double semiPerimeter = calculatePerimeter() / 2.0;
        double radicand = semiPerimeter
                * (semiPerimeter - sideA)
                * (semiPerimeter - sideB)
                * (semiPerimeter - sideC);
        // Clamp tiny negative floating-point rounding residuals on very thin triangles.
        return Math.sqrt(Math.max(0.0, radicand));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public String getShapeType() {
        return "Triangle";
    }

    @Override
    public String getDimensionsDescription() {
        return String.format(Locale.US, "sideA=%.2f, sideB=%.2f, sideC=%.2f", sideA, sideB, sideC);
    }
}
