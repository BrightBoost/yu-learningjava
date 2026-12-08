package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.awt.Point;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TurtlePainterApp {
    private static final int MAX_CANVAS_SIZE = 4000;

    private final Scanner scanner = new Scanner(System.in);
    private final List<Shape> shapes = new ArrayList<>();
    private World world;

    public static void main(String[] args) {
        new TurtlePainterApp().run();
    }

    private void run() {
        System.out.println("Welcome to Turtle Painter!");
        // Create the initial canvas once, then return to the menu after each action.
        int width = readInt("Canvas width (1-" + MAX_CANVAS_SIZE + "): ", 1, MAX_CANVAS_SIZE);
        int height = readInt("Canvas height (1-" + MAX_CANVAS_SIZE + "): ", 1, MAX_CANVAS_SIZE);
        world = new World(width, height, Color.WHITE);
        System.out.println("Canvas coordinates use the center as (0, 0).");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ", 0, 4);
            switch (choice) {
                case 1 -> addShape();
                case 2 -> saveImage();
                case 3 -> savePainting();
                case 4 -> openPainting();
                case 0 -> running = false;
                default -> throw new IllegalStateException("Unexpected menu choice.");
            }
        }

        world.close();
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1) Add Shape");
        System.out.println("2) Save Image");
        System.out.println("3) Save Painting");
        System.out.println("4) Open Painting");
        System.out.println("0) Exit");
    }

    private void addShape() {
        // Gather the shared shape details after collecting the type-specific size.
        System.out.println("1) Square  2) Circle  3) Triangle");
        int choice = readInt("Which shape? ", 1, 3);
        String type = switch (choice) {
            case 1 -> "square";
            case 2 -> "circle";
            case 3 -> "triangle";
            default -> throw new IllegalStateException("Unexpected shape choice.");
        };

        double size = readPositiveDouble(type.equals("circle")
                ? "Circle radius: " : type + " side length: ");
        double borderWidth = readPositiveDouble("Border width: ");
        Color color = readColor("Border color (name or #RRGGBB): ");
        int x = readInt("Location x: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int y = readInt("Location y: ", Integer.MIN_VALUE, Integer.MAX_VALUE);

        Shape shape = createShape(type, world, new Point(x, y), color, borderWidth, size);
        shapes.add(shape);
        shape.paint();
        System.out.println("Added and painted a " + type + ".");
    }

    private void saveImage() {
        Path path = readPath("Image filename (PNG): ", ".png");
        try {
            world.saveAs(path);
            System.out.println("Image saved to " + path.toAbsolutePath());
        } catch (IOException exception) {
            System.out.println("Could not save image: " + exception.getMessage());
        }
    }

    private void savePainting() {
        Path path = readPath("Painting filename (CSV): ", ".csv");
        try {
            PaintingFile.save(path, world, shapes);
            System.out.println("Painting saved to " + path.toAbsolutePath());
        } catch (IOException exception) {
            System.out.println("Could not save painting: " + exception.getMessage());
        }
    }

    private void openPainting() {
        Path path = readPath("Painting filename to open: ", ".csv");
        try {
            // Load and paint into a replacement before discarding the current canvas.
            PaintingFile.Painting savedPainting = PaintingFile.load(path);
            World replacementWorld = new World(savedPainting.width(), savedPainting.height(),
                    savedPainting.background());
            List<Shape> replacementShapes = new ArrayList<>();
            for (PaintingFile.SavedShape savedShape : savedPainting.shapes()) {
                Shape shape = createShape(savedShape.type(), replacementWorld, savedShape.location(),
                        savedShape.color(), savedShape.borderWidth(), savedShape.size());
                shape.paint();
                replacementShapes.add(shape);
            }

            world.close();
            world = replacementWorld;
            shapes.clear();
            shapes.addAll(replacementShapes);
            System.out.println("Painting opened from " + path.toAbsolutePath());
        } catch (IOException | IllegalArgumentException exception) {
            System.out.println("Could not open painting: " + exception.getMessage());
        }
    }

    private Shape createShape(String type, World targetWorld, Point location,
                              Color color, double borderWidth, double size) {
        return switch (type) {
            case "square" -> new Square(targetWorld, location, color, borderWidth, size);
            case "circle" -> new Circle(targetWorld, location, color, borderWidth, size);
            case "triangle" -> new Triangle(targetWorld, location, color, borderWidth, size);
            default -> throw new IllegalArgumentException("Unknown shape: " + type);
        };
    }

    private int readInt(String prompt, int minimum, int maximum) {
        while (true) {
            String value = readLine(prompt);
            try {
                int number = Integer.parseInt(value);
                if (number >= minimum && number <= maximum) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                // Show the same friendly prompt for malformed and out-of-range values.
            }
            System.out.println("Enter a whole number between " + minimum + " and " + maximum + ".");
        }
    }

    private double readPositiveDouble(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                double number = Double.parseDouble(value);
                if (Double.isFinite(number) && number > 0 && number <= Shape.MAX_DRAW_SIZE) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                // Ask again instead of allowing an invalid size to reach a shape.
            }
            System.out.println("Enter a positive number no greater than " + Shape.MAX_DRAW_SIZE + ".");
        }
    }

    private Color readColor(String prompt) {
        while (true) {
            try {
                return ColorUtils.parse(readLine(prompt));
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private Path readPath(String prompt, String defaultExtension) {
        String value = readLine(prompt);
        if (!value.contains(".")) {
            value += defaultExtension;
        }
        return Path.of(value);
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
