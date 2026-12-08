package com.pluralsight.turtlepaint;

import java.awt.Color;

/**
 * A small turtle that draws straight lines on a World as it moves.
 */
public class Turtle {
    private final World world;
    private double x;
    private double y;
    private double heading;
    private double penWidth = 1;
    private Color color = Color.BLACK;
    private boolean penDown = true;

    public Turtle(World world) {
        this.world = world;
    }

    public void forward(double distance) {
        double radians = Math.toRadians(heading);
        double nextX = x + Math.cos(radians) * distance;
        double nextY = y + Math.sin(radians) * distance;

        if (penDown) {
            world.drawLine(x, y, nextX, nextY, penWidth, color);
        }
        x = nextX;
        y = nextY;
    }

    public void turnLeft(double degrees) {
        heading = normalizeHeading(heading + degrees);
    }

    public void turnRight(double degrees) {
        heading = normalizeHeading(heading - degrees);
    }

    public void setHeading(double degrees) {
        heading = normalizeHeading(degrees);
    }

    public void setPenWidth(double penWidth) {
        if (penWidth <= 0) {
            throw new IllegalArgumentException("Pen width must be positive.");
        }
        this.penWidth = penWidth;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void penUp() {
        penDown = false;
    }

    public void penDown() {
        penDown = true;
    }

    public void goTo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    private double normalizeHeading(double degrees) {
        return ((degrees % 360) + 360) % 360;
    }
}
