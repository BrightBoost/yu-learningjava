package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.awt.Point;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads and writes the optional pipe-delimited painting format.
 */
public final class PaintingFile {
    private PaintingFile() {
    }

    static void save(Path path, World world, List<Shape> shapes) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("width|height|background");
        lines.add(world.getWidth() + "|" + world.getHeight() + "|"
                + ColorUtils.toHex(world.getBackground()));
        lines.add("shape|x|y|border|color|width|height");

        for (Shape shape : shapes) {
            Point location = shape.getLocation();
            String width = formatNumber(shape.getSize());
            String height = shape.getType().equals("square") ? width : "0";
            lines.add(String.join("|", shape.getType(), Integer.toString(location.x),
                    Integer.toString(location.y), formatNumber(shape.getBorderWidth()),
                    ColorUtils.toHex(shape.getColor()), width, height));
        }

        Files.write(path, lines);
    }

    static Painting load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path).stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .toList();

        if (lines.size() < 2) {
            throw new IOException("Painting file is missing its canvas dimensions.");
        }

        try {
            String[] canvas = lines.get(1).split("\\|", -1);
            if (canvas.length != 3 || !lines.get(0).startsWith("width|height|")) {
                throw new IOException("Expected width, height, and background on the first two lines.");
            }

            int width = Integer.parseInt(canvas[0]);
            int height = Integer.parseInt(canvas[1]);
            if (width <= 0 || height <= 0 || width > 4000 || height > 4000) {
                throw new IOException("Canvas width and height must be between 1 and 4000.");
            }

            Color background = ColorUtils.parse(canvas[2]);
            List<SavedShape> shapes = new ArrayList<>();
            for (int lineNumber = 2; lineNumber < lines.size(); lineNumber++) {
                String[] columns = lines.get(lineNumber).split("\\|", -1);
                if (lineNumber == 2 && columns[0].equalsIgnoreCase("shape")) {
                    continue;
                }
                if (columns.length < 6) {
                    throw new IOException("Shape row " + (lineNumber + 1) + " has too few columns.");
                }

                String type = columns[0].toLowerCase();
                int x = Integer.parseInt(columns[1]);
                int y = Integer.parseInt(columns[2]);
                double border = Double.parseDouble(columns[3]);
                Color color = ColorUtils.parse(columns[4]);
                double size = Double.parseDouble(columns[5]);
                if (!type.equals("square") && !type.equals("circle") && !type.equals("triangle")) {
                    throw new IOException("Unknown shape on row " + (lineNumber + 1) + ": " + type);
                }
                if (!Double.isFinite(border) || border <= 0 || border > Shape.MAX_DRAW_SIZE
                        || !Double.isFinite(size) || size <= 0 || size > Shape.MAX_DRAW_SIZE) {
                    throw new IOException("Border width and shape size must be between 0 and "
                            + Shape.MAX_DRAW_SIZE + " (row "
                            + (lineNumber + 1) + ").");
                }
                shapes.add(new SavedShape(type, new Point(x, y), color, border, size));
            }

            return new Painting(width, height, background, shapes);
        } catch (IllegalArgumentException exception) {
            throw new IOException("Painting file contains an invalid number or color.", exception);
        }
    }

    private static String formatNumber(double number) {
        return number == Math.rint(number)
                ? Long.toString((long) number)
                : Double.toString(number);
    }

    record SavedShape(String type, Point location, Color color, double borderWidth, double size) {
    }

    record Painting(int width, int height, Color background, List<SavedShape> shapes) {
    }
}
