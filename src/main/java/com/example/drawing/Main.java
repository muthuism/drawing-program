package com.example.drawing;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public final class Main {
    private Main() {}

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Canvas canvas = null;

        while (true) {
            System.out.print("enter command: ");
            String input = reader.readLine();

            if (input == null) {
                break;
            }
            if (input.isBlank()) {
                continue;
            }

            try {
                CommandParser.Command command = CommandParser.parse(input);

                if (command instanceof CommandParser.Quit) {
                    break;
                }

                if (command instanceof CommandParser.Create c) {
                    canvas = new Canvas(c.width(), c.height());
                } else {
                    if (canvas == null) {
                        throw new IllegalStateException("Create a canvas first using: C w h");
                    }

                    if (command instanceof CommandParser.Line l) {
                        canvas.drawLine(l.x1(), l.y1(), l.x2(), l.y2());
                    } else if (command instanceof CommandParser.Rectangle r) {
                        canvas.drawRectangle(r.x1(), r.y1(), r.x2(), r.y2());
                    } else if (command instanceof CommandParser.Fill f) {
                        canvas.bucketFill(f.x(), f.y(), f.colour());
                    }
                }

                System.out.println(canvas == null ? "" : canvas.render());
                if (canvas != null) {
                    System.out.println();
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
                System.out.println();
            }
        }
    }
}
