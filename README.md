# Drawing Program

A small command-line drawing application implementing the required `C`, `L`, `R`, `B`, and `Q` commands.

## Requirements

- Java 17+ available as `java` and `javac` in `PATH`.
- No external dependencies are required.
- `start.sh` performs a clean compilation on every invocation.

## Run

From the project root:

```bash
chmod +x start.sh
./start.sh
```

Then enter commands, for example:

```text
C 20 4
L 1 2 6 2
L 6 3 6 4
R 14 1 18 3
B 10 3 o
Q
```

Coordinates are **1-based**, with `(1,1)` at the canvas's upper-left corner.

## Commands

| Command | Meaning |
|---|---|
| `C w h` | Create a new canvas |
| `L x1 y1 x2 y2` | Draw a horizontal or vertical line using `x` |
| `R x1 y1 x2 y2` | Draw a rectangle using `x` |
| `B x y c` | Bucket-fill the connected area containing `(x,y)` with character `c` |
| `Q` | Quit |

## Output

A canvas is rendered with a one-character border on every side. The logical canvas is exactly `w × h`; the border is presentation only.

## Decisions and special cases

1. **No canvas yet:** drawing/fill commands are rejected with a clear message.
2. **Invalid dimensions:** width and height must be positive integers.
3. **Coordinates:** all coordinates are 1-based and must be inside the canvas.
4. **Lines:** only horizontal and vertical lines are accepted. Diagonal lines are rejected.
5. **Rectangle:** the command requires the first point to be the upper-left corner and the second point the lower-right corner, as specified.
6. **Out-of-range drawing:** the entire requested shape must fit inside the canvas; otherwise the command is rejected rather than partially drawing it.
7. **Fill:** four-way connectivity (up/down/left/right) is used, matching conventional paint-bucket behavior. Diagonal cells are not connected.
8. **Fill character:** exactly one non-whitespace character is required.
9. **Filling an existing colour:** if the target already contains the requested character, no change is needed.
10. **Commands are atomic:** validation occurs before mutation, so invalid commands never leave a partially modified canvas.
11. **Input:** blank lines are ignored; unknown commands and malformed commands produce an error and the application continues.
12. **Clean start:** `start.sh` deletes its build directory and recompiles on every run. The application stores no persistent state.

## Design

The implementation separates responsibilities:

- `Main` — CLI loop and user interaction.
- `Canvas` — owns the grid and drawing/fill operations.
- `Point` — small immutable coordinate value object.
- `CommandParser` — parses and validates command syntax.

The bucket fill uses an iterative queue instead of recursive DFS, avoiding stack overflow on large canvases.

## Tests

A dependency-free test suite is included under `src/test/java`. To run it:

```bash
rm -rf .test-build
mkdir .test-build
find src/main/java src/test/java -name '*.java' -print0 | xargs -0 javac -d .test-build
java -cp .test-build com.example.drawing.CanvasTest
```
