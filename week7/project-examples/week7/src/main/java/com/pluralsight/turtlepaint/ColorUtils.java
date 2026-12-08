package com.pluralsight.turtlepaint;

import java.awt.Color;
import java.util.Locale;
import java.util.Map;

public final class ColorUtils {
    private static final Map<String, Color> NAMED_COLORS = Map.ofEntries(
            Map.entry("black", Color.BLACK),
            Map.entry("blue", Color.BLUE),
            Map.entry("cyan", Color.CYAN),
            Map.entry("gray", Color.GRAY),
            Map.entry("green", Color.GREEN),
            Map.entry("magenta", Color.MAGENTA),
            Map.entry("orange", Color.ORANGE),
            Map.entry("pink", Color.PINK),
            Map.entry("red", Color.RED),
            Map.entry("white", Color.WHITE),
            Map.entry("yellow", Color.YELLOW)
    );

    private ColorUtils() {
    }

    static Color parse(String value) {
        String normalized = value.trim().toLowerCase(Locale.ROOT);
        Color namedColor = NAMED_COLORS.get(normalized);
        if (namedColor != null) {
            return namedColor;
        }

        try {
            return Color.decode(normalized);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                    "Use a color name (like blue) or a hex value (like #3366cc).", exception);
        }
    }

    static String toHex(Color color) {
        return String.format(Locale.ROOT, "#%02x%02x%02x",
                color.getRed(), color.getGreen(), color.getBlue());
    }
}
