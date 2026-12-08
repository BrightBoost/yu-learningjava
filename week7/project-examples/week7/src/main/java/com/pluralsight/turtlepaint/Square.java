package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.awt.Point;

public class Square extends Shape {
    private final double sideLength;

    public Square(World world, Point location, Color color, double borderWidth, double sideLength) {
        super(world, location, color, borderWidth);
        this.sideLength = validateSize(sideLength, "Square side length");
    }

    @Override
    public void paint() {
        prepareTurtle();
        Point center = getLocation();

        // Start at the lower-left corner, then trace all four equal sides.
        turtle.penUp();
        turtle.goTo(center.x - sideLength / 2, center.y - sideLength / 2);
        turtle.setHeading(0);
        turtle.penDown();
        for (int side = 0; side < 4; side++) {
            turtle.forward(sideLength);
            turtle.turnLeft(90);
        }
    }

    @Override
    public String getType() {
        return "square";
    }

    @Override
    public double getSize() {
        return sideLength;
    }
}
