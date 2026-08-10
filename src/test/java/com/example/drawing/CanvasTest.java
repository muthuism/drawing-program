package com.example.drawing;

public final class CanvasTest {
    public static void main(String[] args) {
        testCreate();
        testHorizontalLine();
        testVerticalLine();
        testRectangle();
        testBucketFill();
        testBucketFillDoesNotCrossLines();
        testInvalidDiagonal();
        testInvalidRectangle();
        testParser();
        System.out.println("All tests passed.");
    }

    private static void testCreate() {
        Canvas c = new Canvas(4, 2);
        assertEquals("------\n|    |\n|    |\n------", c.render());
    }

    private static void testHorizontalLine() {
        Canvas c = new Canvas(6, 3);
        c.drawLine(1, 2, 4, 2);
        assertEquals('x', c.pixelAt(3, 2));
        assertEquals(' ', c.pixelAt(5, 2));
    }

    private static void testVerticalLine() {
        Canvas c = new Canvas(6, 3);
        c.drawLine(2, 1, 2, 3);
        assertEquals('x', c.pixelAt(2, 2));
    }

    private static void testRectangle() {
        Canvas c = new Canvas(6, 4);
        c.drawRectangle(2, 1, 5, 3);
        assertEquals('x', c.pixelAt(2, 1));
        assertEquals('x', c.pixelAt(5, 2));
        assertEquals('x', c.pixelAt(4, 3));
        assertEquals(' ', c.pixelAt(3, 2));
    }

    private static void testBucketFill() {
        Canvas c = new Canvas(5, 3);
        c.bucketFill(2, 2, 'o');
        assertEquals('o', c.pixelAt(1, 1));
        assertEquals('o', c.pixelAt(5, 3));
    }

    private static void testBucketFillDoesNotCrossLines() {
        Canvas c = new Canvas(5, 3);
        c.drawLine(3, 1, 3, 3);
        c.bucketFill(1, 1, 'o');
        assertEquals('o', c.pixelAt(2, 2));
        assertEquals(' ', c.pixelAt(4, 2));
        assertEquals('x', c.pixelAt(3, 2));
    }

    private static void testInvalidDiagonal() {
        Canvas c = new Canvas(5, 5);
        assertThrows(() -> c.drawLine(1, 1, 2, 2));
    }

    private static void testInvalidRectangle() {
        Canvas c = new Canvas(5, 5);
        assertThrows(() -> c.drawRectangle(4, 4, 2, 2));
    }

    private static void testParser() {
        CommandParser.Command command = CommandParser.parse("B 10 3 o");
        if (!(command instanceof CommandParser.Fill fill)
                || fill.x() != 10 || fill.y() != 3 || fill.colour() != 'o') {
            throw new AssertionError("Parser test failed");
        }
    }

    private static void assertEquals(char expected, char actual) {
        if (expected != actual) {
            throw new AssertionError("Expected '" + expected + "' but got '" + actual + "'");
        }
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected:\n" + expected + "\nActual:\n" + actual);
        }
    }

    private static void assertThrows(Runnable operation) {
        try {
            operation.run();
            throw new AssertionError("Expected operation to throw");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }
}
