package com.example.drawing;

public final class CommandParser {
    private CommandParser() {}

    public sealed interface Command permits Create, Line, Rectangle, Fill, Quit {}

    public record Create(int width, int height) implements Command {}
    public record Line(int x1, int y1, int x2, int y2) implements Command {}
    public record Rectangle(int x1, int y1, int x2, int y2) implements Command {}
    public record Fill(int x, int y, char colour) implements Command {}
    public record Quit() implements Command {}

    public static Command parse(String input) {
        String[] tokens = input.trim().split("\\s+");
        String op = tokens[0].toUpperCase();

        return switch (op) {
            case "C" -> {
                requireCount(tokens, 3);
                yield new Create(parsePositiveInt(tokens[1], "width"),
                                 parsePositiveInt(tokens[2], "height"));
            }
            case "L" -> {
                requireCount(tokens, 5);
                yield new Line(parseInt(tokens[1]), parseInt(tokens[2]),
                               parseInt(tokens[3]), parseInt(tokens[4]));
            }
            case "R" -> {
                requireCount(tokens, 5);
                yield new Rectangle(parseInt(tokens[1]), parseInt(tokens[2]),
                                    parseInt(tokens[3]), parseInt(tokens[4]));
            }
            case "B" -> {
                requireCount(tokens, 4);
                if (tokens[3].length() != 1) {
                    throw new IllegalArgumentException("Fill colour must be exactly one character");
                }
                yield new Fill(parseInt(tokens[1]), parseInt(tokens[2]), tokens[3].charAt(0));
            }
            case "Q" -> {
                requireCount(tokens, 1);
                yield new Quit();
            }
            default -> throw new IllegalArgumentException("Unknown command: " + tokens[0]);
        };
    }

    private static void requireCount(String[] tokens, int expected) {
        if (tokens.length != expected) {
            throw new IllegalArgumentException(
                "Expected " + (expected - 1) + " argument(s) for command " + tokens[0]);
        }
    }

    private static int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid integer: " + value);
        }
    }

    private static int parsePositiveInt(String value, String name) {
        int number = parseInt(value);
        if (number <= 0) {
            throw new IllegalArgumentException(name + " must be positive");
        }
        return number;
    }
}
