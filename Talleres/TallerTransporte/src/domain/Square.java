package domain;

import java.util.Locale;

/**
 * Square shape defined by the length of one side.
 */
public class Square extends Shape {

    private double side;

    /**
     * Creates a square centered at (x, y) with the given side length.
     *
     * @param id   unique shape identifier
     * @param x    x-coordinate of the center
     * @param y    y-coordinate of the center
     * @param side side length (must be positive)
     */
    public Square(String id, double x, double y, double side) {
        super(id, x, y);
        this.side = validatePositive(side, "Side");
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = validatePositive(side, "Side");
    }

    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 4.0 * side;
    }

    @Override
    public String getShapeType() {
        return "Square";
    }

    @Override
    public String getDimensionsDescription() {
        return String.format(Locale.US, "side=%.2f", side);
    }
}
