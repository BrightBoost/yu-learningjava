package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.awt.Point;

public class Triangle extends Shape {
    private final double sideLength;

    public Triangle(World world, Point location, Color color, double borderWidth, double sideLength) {
        super(world, location, color, borderWidth);
        this.sideLength = validateSize(sideLength, "Triangle side length");
    }

    @Override
    public void paint() {
        prepareTurtle();
        Point center = getLocation();
        double triangleHeight = Math.sqrt(3) * sideLength / 2;

        // Place the triangle's centroid at the requested location.
        turtle.penUp();
        turtle.goTo(center.x, center.y + 2 * triangleHeight / 3);
        turtle.setHeading(300);
        turtle.penDown();
        for (int side = 0; side < 3; side++) {
            turtle.forward(sideLength);
            turtle.turnRight(120);
        }
    }

    @Override
    public String getType() {
        return "triangle";
    }

    @Override
    public double getSize() {
        return sideLength;
    }
}
