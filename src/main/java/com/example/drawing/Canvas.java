package com.example.drawing;

import java.util.ArrayDeque;
import java.util.Queue;

public final class Canvas {
    private static final char EMPTY = ' ';
    private static final char LINE = 'x';

    private final int width;
    private final int height;
    private final char[][] pixels;

    public Canvas(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Canvas width and height must be positive");
        }
        this.width = width;
        this.height = height;
        this.pixels = new char[height][width];

        for (int y = 0; y < height; y++) {
            java.util.Arrays.fill(pixels[y], EMPTY);
        }
    }

    public void drawLine(int x1, int y1, int x2, int y2) {
        validatePoint(x1, y1);
        validatePoint(x2, y2);

        if (x1 != x2 && y1 != y2) {
            throw new IllegalArgumentException("Only horizontal or vertical lines are supported");
        }

        if (x1 == x2) {
            int start = Math.min(y1, y2);
            int end = Math.max(y1, y2);
            for (int y = start; y <= end; y++) {
                pixels[y - 1][x1 - 1] = LINE;
            }
        } else {
            int start = Math.min(x1, x2);
            int end = Math.max(x1, x2);
            for (int x = start; x <= end; x++) {
                pixels[y1 - 1][x - 1] = LINE;
            }
        }
    }

    public void drawRectangle(int x1, int y1, int x2, int y2) {
        validatePoint(x1, y1);
        validatePoint(x2, y2);

        if (x1 > x2 || y1 > y2) {
            throw new IllegalArgumentException(
                "Rectangle requires upper-left (x1,y1) and lower-right (x2,y2) coordinates");
        }

        drawLine(x1, y1, x2, y1);
        drawLine(x1, y2, x2, y2);
        drawLine(x1, y1, x1, y2);
        drawLine(x2, y1, x2, y2);
    }

    public void bucketFill(int x, int y, char colour) {
        validatePoint(x, y);
        if (Character.isWhitespace(colour)) {
            throw new IllegalArgumentException("Fill colour cannot be whitespace");
        }

        int targetX = x - 1;
        int targetY = y - 1;
        char target = pixels[targetY][targetX];

        if (target == colour) {
            return;
        }

        Queue<Point> queue = new ArrayDeque<>();
        queue.add(new Point(targetX, targetY));
        pixels[targetY][targetX] = colour;

        final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            Point p = queue.remove();

            for (int[] direction : directions) {
                int nx = p.x() + direction[0];
                int ny = p.y() + direction[1];

                if (nx >= 0 && nx < width && ny >= 0 && ny < height
                        && pixels[ny][nx] == target) {
                    pixels[ny][nx] = colour;
                    queue.add(new Point(nx, ny));
                }
            }
        }
    }

    public String render() {
        StringBuilder output = new StringBuilder();
        String border = "-".repeat(width + 2);
        output.append(border).append('\n');

        for (char[] row : pixels) {
            output.append('|');
            output.append(row);
            output.append('|').append('\n');
        }

        output.append(border);
        return output.toString();
    }

    char pixelAt(int x, int y) {
        validatePoint(x, y);
        return pixels[y - 1][x - 1];
    }

    private void validatePoint(int x, int y) {
        if (x < 1 || x > width || y < 1 || y > height) {
            throw new IllegalArgumentException(
                "Point (" + x + "," + y + ") is outside the canvas");
        }
    }
}
