package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.awt.Point;
import java.util.Objects;

/**
 * Shared shape state and painting setup. Concrete shapes provide their own paths.
 */
public abstract class Shape implements Paintable {
    static final double MAX_DRAW_SIZE = 1_000_000;

    protected final Turtle turtle;
    private final Point location;
    private final Color color;
    private final double borderWidth;

    protected Shape(World world, Point location, Color color, double borderWidth) {
        this.turtle = new Turtle(Objects.requireNonNull(world));
        this.location = new Point(Objects.requireNonNull(location));
        this.color = Objects.requireNonNull(color);
        this.borderWidth = validateSize(borderWidth, "Border width");
    }

    protected static double validateSize(double size, String description) {
        if (!Double.isFinite(size) || size <= 0 || size > MAX_DRAW_SIZE) {
            throw new IllegalArgumentException(description + " must be between 0 and "
                    + MAX_DRAW_SIZE + ".");
        }
        return size;
    }

    public Point getLocation() {
        return new Point(location);
    }

    public Color getColor() {
        return color;
    }

    public double getBorderWidth() {
        return borderWidth;
    }

    protected void prepareTurtle() {
        turtle.setColor(color);
        turtle.setPenWidth(borderWidth);
    }

    public abstract String getType();

    public abstract double getSize();
}
