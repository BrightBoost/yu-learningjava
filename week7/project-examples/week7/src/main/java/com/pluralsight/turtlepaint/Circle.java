package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.awt.Point;

public class Circle extends Shape {
    private final double radius;

    public Circle(World world, Point location, Color color, double borderWidth, double radius) {
        super(world, location, color, borderWidth);
        this.radius = validateSize(radius, "Circle radius");
    }

    @Override
    public void paint() {
        prepareTurtle();
        Point center = getLocation();
        int segments = 120;
        double segmentLength = 2 * Math.PI * radius / segments;

        // A short sequence of straight turtle moves approximates a smooth circle.
        turtle.penUp();
        turtle.goTo(center.x + radius, center.y);
        turtle.setHeading(90);
        turtle.penDown();
        for (int segment = 0; segment < segments; segment++) {
            turtle.forward(segmentLength);
            turtle.turnRight(360.0 / segments);
        }
    }

    @Override
    public String getType() {
        return "circle";
    }

    @Override
    public double getSize() {
        return radius;
    }
}
