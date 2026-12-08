package com.pluralsight.turtlepaint;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.awt.geom.Line2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;

/**
 * The drawing canvas. Turtle coordinates use the center of the canvas as (0, 0).
 */
public class World {
    private final int width;
    private final int height;
    private final Color background;
    private final BufferedImage image;
    private final JLabel imageLabel;
    private final JFrame window;

    public World(int width, int height, Color background) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Canvas dimensions must be positive.");
        }

        this.width = width;
        this.height = height;
        this.background = background;
        this.image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        this.imageLabel = new JLabel(new ImageIcon(image));
        this.window = GraphicsEnvironment.isHeadless() ? null : new JFrame("Turtle Painter");

        Graphics2D graphics = image.createGraphics();
        graphics.setColor(background);
        graphics.fillRect(0, 0, width, height);
        graphics.dispose();

        if (window != null) {
            SwingUtilities.invokeLater(() -> {
                window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                window.setContentPane(imageLabel);
                window.pack();
                window.setLocationByPlatform(true);
                window.setVisible(true);
            });
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Color getBackground() {
        return background;
    }

    /**
     * Converts turtle coordinates, whose origin is centered, to image pixels.
     */
    synchronized void drawLine(double startX, double startY, double endX, double endY,
                               double penWidth, Color color) {
        Graphics2D graphics = image.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setColor(color);
        graphics.setStroke(new java.awt.BasicStroke((float) penWidth,
                java.awt.BasicStroke.CAP_ROUND, java.awt.BasicStroke.JOIN_ROUND));

        double pixelStartX = width / 2.0 + startX;
        double pixelStartY = height / 2.0 - startY;
        double pixelEndX = width / 2.0 + endX;
        double pixelEndY = height / 2.0 - endY;
        graphics.draw(new Line2D.Double(pixelStartX, pixelStartY, pixelEndX, pixelEndY));
        graphics.dispose();

        if (imageLabel != null) {
            SwingUtilities.invokeLater(imageLabel::repaint);
        }
    }

    public void saveAs(Path file) throws IOException {
        String fileName = file.getFileName().toString();
        int dot = fileName.lastIndexOf('.');
        String format = dot < 0 ? "png" : fileName.substring(dot + 1).toLowerCase();
        if (!ImageIO.write(image, format, file.toFile())) {
            throw new IOException("Unsupported image format: " + format);
        }
    }

    public void close() {
        if (window != null) {
            SwingUtilities.invokeLater(window::dispose);
        }
    }
}
